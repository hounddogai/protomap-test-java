package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationBundleEngines {
    private ValidationBundleEngines() {}

    public static ValidationBundleEngine defaultValidationBundleEngine(Registry flags) {
        return new ValidationBundleEngine(
                new ArrayList<>(List.of(
                        new TieredValidationBundleAdjuster(
                                new ArrayList<>(List.of(443.0, 1635.0, 8707.0, 8819.0)),
                                new ArrayList<>(List.of(0.83, 1.15, 1.09, 1.04))),
                        new MinimumValidationBundleAdjuster(29.6),
                        new FlaggedValidationBundleAdjuster(flags, "validation-bundle-weighted", 0.8),
                        new PercentValidationBundleAdjuster(-23.2),
                        new RoundingValidationBundleAdjuster(0.5))),
                new ArrayList<>(),
                3.2,
                95846.8);
    }
}
