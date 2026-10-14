package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationDigestEngines {
    private ValidationDigestEngines() {}

    public static ValidationDigestEngine defaultValidationDigestEngine(Registry flags) {
        return new ValidationDigestEngine(
                new ArrayList<>(List.of(
                        new ValidationDigestCostOffsetAdjuster(0.63),
                        new TieredValidationDigestAdjuster(
                                new ArrayList<>(List.of(3640.0, 5913.0, 6639.0)),
                                new ArrayList<>(List.of(1.13, 1.19, 0.87))),
                        new CountryValidationDigestAdjuster(new HashMap<>(Map.of("south", 1.14, "online", 1.18, "north", 1.02))),
                        new MinimumValidationDigestAdjuster(48.9),
                        new FlaggedValidationDigestAdjuster(flags, "validation-digest-strict", -5.3),
                        new RoundingValidationDigestAdjuster(0.25))),
                new ArrayList<>(),
                1.6,
                33173.9);
    }
}
