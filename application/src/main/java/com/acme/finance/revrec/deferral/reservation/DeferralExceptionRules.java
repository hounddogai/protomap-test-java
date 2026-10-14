package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public final class DeferralExceptionRules {
    private DeferralExceptionRules() {}

    public static DeferralExceptionValidator defaultDeferralExceptionValidator() {
        return new DeferralExceptionValidator(
                new ArrayList<>(List.of(
                        new DeferralExceptionRequiredCodeRule("deferral exception needs this field"),
                        new DeferralExceptionSequenceRangeRule(16, 3600),
                        new DeferralExceptionActiveGuardRule(16),
                        new DeferralExceptionLabelLengthRule(86400),
                        new DeferralExceptionNameLengthRule(255),
                        new DeferralExceptionAmountRangeRule(7.9, 530.5))));
    }
}
