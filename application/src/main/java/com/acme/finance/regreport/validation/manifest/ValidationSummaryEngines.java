package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationSummaryEngines {
    private ValidationSummaryEngines() {}

    public static ValidationSummaryEngine defaultValidationSummaryEngine(Registry flags) {
        return new ValidationSummaryEngine(
                new ArrayList<>(List.of(
                        new LabelValidationSummaryAdjuster(new HashMap<>(Map.of("east", 0.93))),
                        new ValidationSummaryDurationMinutesOffsetAdjuster(0.64),
                        new FlaggedValidationSummaryAdjuster(flags, "validation-summary-seasonal", -1.7),
                        new RoundingValidationSummaryAdjuster(0.5))),
                new ArrayList<>(),
                4.2,
                56516.6);
    }
}
