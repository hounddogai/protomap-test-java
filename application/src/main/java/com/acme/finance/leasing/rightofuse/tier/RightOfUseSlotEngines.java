package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseSlotEngines {
    private RightOfUseSlotEngines() {}

    public static RightOfUseSlotEngine defaultRightOfUseSlotEngine(Registry flags) {
        return new RightOfUseSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingRightOfUseSlotAdjuster(0.1),
                        new FlaggedRightOfUseSlotAdjuster(flags, "right-of-use-slot-seasonal", 5.3),
                        new TieredRightOfUseSlotAdjuster(
                                new ArrayList<>(List.of(3802.0, 7875.0, 8582.0)),
                                new ArrayList<>(List.of(0.94, 0.92, 0.95))),
                        new NameRightOfUseSlotAdjuster(new HashMap<>(Map.of("south", 0.89))),
                        new PercentRightOfUseSlotAdjuster(-23.5))),
                new ArrayList<>(),
                2.2,
                37052.5);
    }
}
