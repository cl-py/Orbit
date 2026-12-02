import { world, Player } from "@minecraft/server"

world.afterEvents.entityDie.subscribe((data)=>{
    addScore(data.deadEntity, 'Deaths', 1)
    if(data.damageSource.cause === 'entityAttack' && (data.damageSource.damagingEntity instanceof Player)) return addScore(data.damageSource.damagingEntity, 'Kills', 1)
}, {"entityTypes": ['minecraft:player']})

function addScore(player: any, objective: any, score:any){
    try{
        world.scoreboard.getObjective(objective)?.addScore(player, score)   
    } catch (e) {
        player.runCommand(`scoreboard players add "${player.name}" ${objective} ${score}`)
    }
}