package com.acme.finance.revrec.billing.slot;

import java.util.ArrayList;
import java.util.List;

public final class BillingNoticeRules {
    private BillingNoticeRules() {}

    public static BillingNoticeValidator defaultBillingNoticeValidator() {
        return new BillingNoticeValidator(
                new ArrayList<>(List.of(
                        new BillingNoticeCodePrefixRule("Q"),
                        new BillingNoticeBatchSizeRangeRule(255, 1000),
                        new BillingNoticeAllowedLabelRule(new ArrayList<>()))));
    }
}
