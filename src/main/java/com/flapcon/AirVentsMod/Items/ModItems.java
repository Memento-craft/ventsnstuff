package com.flapcon.AirVentsMod.Items;


import com.flapcon.AirVentsMod.AirVentsMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AirVentsMod.MODID);

    public static final DeferredItem<Item> NOTAGUN = ITEMS.register("glock",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> LOLIPOP = ITEMS.register("loli",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
