package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ExposureEntryRules {
    private ExposureEntryRules() {}

    public static ExposureEntryValidator defaultExposureEntryValidator() {
        return new ExposureEntryValidator(
                new ArrayList<>(List.of(
                        new ExposureEntryEntityCodeLengthRule(80),
                        new ExposureEntryRequiredEntityCodeRule("exposure entry needs a value"),
                        new ExposureEntryContactEmailLengthRule(64))));
    }
}
