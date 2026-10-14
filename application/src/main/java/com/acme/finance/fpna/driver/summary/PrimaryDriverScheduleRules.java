package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDriverScheduleRules {
    private PrimaryDriverScheduleRules() {}

    public static PrimaryDriverScheduleValidator defaultPrimaryDriverScheduleValidator() {
        return new PrimaryDriverScheduleValidator(
                new ArrayList<>(List.of(
                        new PrimaryDriverScheduleScoreRangeRule(2.1, 290.2),
                        new PrimaryDriverScheduleCategoryLengthRule(3600),
                        new PrimaryDriverScheduleEntityCodeLengthRule(64),
                        new PrimaryDriverScheduleRequiredCategoryRule("primary driver schedule needs a value"),
                        new PrimaryDriverScheduleLabelLengthRule(64))));
    }
}
