package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationAllocationEngines {
    private ValidationAllocationEngines() {}

    public static ValidationAllocationEngine defaultValidationAllocationEngine(Registry flags) {
        return new ValidationAllocationEngine(
                new ArrayList<>(List.of(
                        new ValidationAllocationAmountOffsetAdjuster(0.69),
                        new FlaggedValidationAllocationAdjuster(flags, "validation-allocation-primary", -0.2),
                        new LocaleValidationAllocationAdjuster(new HashMap<>(Map.of("south", 1.12))),
                        new PercentValidationAllocationAdjuster(2.0),
                        new RoundingValidationAllocationAdjuster(0.5))),
                new ArrayList<>(),
                4.4,
                57515.9);
    }
}
