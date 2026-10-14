package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public final class DeferralRequestRules {
    private DeferralRequestRules() {}

    public static DeferralRequestValidator defaultDeferralRequestValidator() {
        return new DeferralRequestValidator(
                new ArrayList<>(List.of(
                        new DeferralRequestLabelLengthRule(255),
                        new DeferralRequestUpdatedAtRangeRule(16, 32),
                        new DeferralRequestLimitRangeRule(120, 255),
                        new DeferralRequestRequiredCurrencyRule("deferral request needs this field"),
                        new DeferralRequestRequiredCodeRule("deferral request needs this field"))));
    }
}
