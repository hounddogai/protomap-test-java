package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationTierEngines {
    private ValidationTierEngines() {}

    public static ValidationTierEngine defaultValidationTierEngine(Registry flags) {
        return new ValidationTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedValidationTierAdjuster(flags, "validation-tier-legacy", -3.1),
                        new RoundingValidationTierAdjuster(1.0),
                        new MinimumValidationTierAdjuster(8.0),
                        new TieredValidationTierAdjuster(
                                new ArrayList<>(List.of(1862.0, 8755.0)),
                                new ArrayList<>(List.of(1.16, 1.1))),
                        new PercentValidationTierAdjuster(-13.6),
                        new LocaleValidationTierAdjuster(new HashMap<>(Map.of("online", 1.25, "retail", 1.02, "south", 1.22))))),
                new ArrayList<>(),
                4.5,
                20195.8);
    }
}
