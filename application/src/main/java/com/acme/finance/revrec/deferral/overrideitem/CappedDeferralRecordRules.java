package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralRecordRules {
    private CappedDeferralRecordRules() {}

    public static CappedDeferralRecordValidator defaultCappedDeferralRecordValidator() {
        return new CappedDeferralRecordValidator(
                new ArrayList<>(List.of(
                        new CappedDeferralRecordRequiredCodeRule("capped deferral record needs this field"),
                        new CappedDeferralRecordCeilingRangeRule(1.0, 3611.8),
                        new CappedDeferralRecordInvoiceRefLengthRule(32),
                        new CappedDeferralRecordApprovalLimitRangeRule(5.7, 917.6),
                        new CappedDeferralRecordCodePrefixRule("ACM"))));
    }
}
