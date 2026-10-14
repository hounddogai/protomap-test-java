package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationEntryEngines {
    private ValidationEntryEngines() {}

    public static ValidationEntryEngine defaultValidationEntryEngine(Registry flags) {
        return new ValidationEntryEngine(
                new ArrayList<>(List.of(
                        new TieredValidationEntryAdjuster(
                                new ArrayList<>(List.of(1063.0, 5130.0)),
                                new ArrayList<>(List.of(1.06, 0.8))),
                        new ValidationEntryCostOffsetAdjuster(0.72),
                        new RoundingValidationEntryAdjuster(0.5),
                        new MinimumValidationEntryAdjuster(23.3),
                        new FlaggedValidationEntryAdjuster(flags, "validation-entry-weighted", -8.9))),
                new ArrayList<>(),
                0.8,
                79373.4);
    }
}
