package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineWindowRules {
    private PendingCreditLineWindowRules() {}

    public static PendingCreditLineWindowValidator defaultPendingCreditLineWindowValidator() {
        return new PendingCreditLineWindowValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineWindowRequiredCodeRule("pending credit line window needs a value"),
                        new PendingCreditLineWindowAllowedSummaryRule(new ArrayList<>(List.of("weighted"))),
                        new PendingCreditLineWindowCreatedAtRangeRule(16, 86400),
                        new PendingCreditLineWindowBatchSizeRangeRule(80, 3600),
                        new PendingCreditLineWindowRequiredTitleRule("pending credit line window needs this field"))));
    }
}
