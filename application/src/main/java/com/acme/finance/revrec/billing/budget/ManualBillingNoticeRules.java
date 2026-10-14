package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public final class ManualBillingNoticeRules {
    private ManualBillingNoticeRules() {}

    public static ManualBillingNoticeValidator defaultManualBillingNoticeValidator() {
        return new ManualBillingNoticeValidator(
                new ArrayList<>(List.of(
                        new ManualBillingNoticeSegmentLengthRule(255),
                        new ManualBillingNoticeCodePrefixRule("REF"),
                        new ManualBillingNoticeCodeLengthRule(3600),
                        new ManualBillingNoticeRequiredSegmentRule("manual billing notice needs this field"))));
    }
}
