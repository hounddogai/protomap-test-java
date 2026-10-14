package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualValidationSlotEngines {
    private ManualValidationSlotEngines() {}

    public static ManualValidationSlotEngine defaultManualValidationSlotEngine(Registry flags) {
        return new ManualValidationSlotEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualValidationSlotAdjuster(flags, "manual-validation-slot-strict", -8.6),
                        new ManualValidationSlotRateOffsetAdjuster(1.41),
                        new CapManualValidationSlotAdjuster(34721.0))),
                new ArrayList<>(),
                0.3,
                23701.2);
    }
}
