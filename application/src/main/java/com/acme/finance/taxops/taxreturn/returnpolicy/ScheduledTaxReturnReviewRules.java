package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnReviewRules {
    private ScheduledTaxReturnReviewRules() {}

    public static ScheduledTaxReturnReviewValidator defaultScheduledTaxReturnReviewValidator() {
        return new ScheduledTaxReturnReviewValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxReturnReviewRequiredCodeRule("scheduled tax return review needs a value"),
                        new ScheduledTaxReturnReviewRequiredTitleRule("scheduled tax return review needs this field"),
                        new ScheduledTaxReturnReviewTitleLengthRule(80),
                        new ScheduledTaxReturnReviewLabelLengthRule(32),
                        new ScheduledTaxReturnReviewCodeLengthRule(64),
                        new ScheduledTaxReturnReviewCodePrefixRule("OPS"))));
    }
}
