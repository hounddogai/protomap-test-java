package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public final class FilingProfileRules {
    private FilingProfileRules() {}

    public static FilingProfileValidator defaultFilingProfileValidator() {
        return new FilingProfileValidator(
                new ArrayList<>(List.of(
                        new FilingProfileCodePrefixRule("REF"),
                        new FilingProfileCodeLengthRule(80),
                        new FilingProfileAllowedUnitRule(new ArrayList<>(List.of("strict", "seasonal"))),
                        new FilingProfileDurationMinutesRangeRule(32, 1000),
                        new FilingProfileUnitLengthRule(3600))));
    }
}
