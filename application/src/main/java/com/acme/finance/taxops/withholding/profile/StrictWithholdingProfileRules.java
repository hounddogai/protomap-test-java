package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public final class StrictWithholdingProfileRules {
    private StrictWithholdingProfileRules() {}

    public static StrictWithholdingProfileValidator defaultStrictWithholdingProfileValidator() {
        return new StrictWithholdingProfileValidator(
                new ArrayList<>(List.of(
                        new StrictWithholdingProfileTagsLimitRule(32, new ArrayList<>(List.of("scheduled", "weighted"))),
                        new StrictWithholdingProfileInvoiceRefLengthRule(1000),
                        new StrictWithholdingProfileUpdatedAtRangeRule(80, 120))));
    }
}
