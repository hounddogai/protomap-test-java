package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientRightOfUseSlotEngines {
    private LenientRightOfUseSlotEngines() {}

    public static LenientRightOfUseSlotEngine defaultLenientRightOfUseSlotEngine(Registry flags) {
        return new LenientRightOfUseSlotEngine(
                new ArrayList<>(List.of(
                        new PercentLenientRightOfUseSlotAdjuster(-10.8),
                        new FlaggedLenientRightOfUseSlotAdjuster(flags, "lenient-right-of-use-slot-default", 0.4),
                        new TieredLenientRightOfUseSlotAdjuster(
                                new ArrayList<>(List.of(280.0, 4453.0, 5286.0)),
                                new ArrayList<>(List.of(0.89, 1.1, 1.08))),
                        new CapLenientRightOfUseSlotAdjuster(44313.0),
                        new LenientRightOfUseSlotVersionOffsetAdjuster(0.34))),
                new ArrayList<>(),
                4.7,
                17605.7);
    }
}
