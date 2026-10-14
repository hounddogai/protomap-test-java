package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnRequestRules {
    private ScheduledTaxReturnRequestRules() {}

    public static ScheduledTaxReturnRequestValidator defaultScheduledTaxReturnRequestValidator() {
        return new ScheduledTaxReturnRequestValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxReturnRequestCodeLengthRule(1000),
                        new ScheduledTaxReturnRequestCodePrefixRule("OPS"),
                        new ScheduledTaxReturnRequestUpdatedAtRangeRule(120, 255),
                        new ScheduledTaxReturnRequestLabelLengthRule(120),
                        new ScheduledTaxReturnRequestArchivedGuardRule(9.5),
                        new ScheduledTaxReturnRequestAllowedCodeRule(new ArrayList<>()))));
    }
}
