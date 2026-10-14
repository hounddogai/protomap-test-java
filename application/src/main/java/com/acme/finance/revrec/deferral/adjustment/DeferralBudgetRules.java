package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DeferralBudgetRules {
    private DeferralBudgetRules() {}

    public static DeferralBudgetValidator defaultDeferralBudgetValidator() {
        return new DeferralBudgetValidator(
                new ArrayList<>(List.of(
                        new DeferralBudgetRequiredUnitRule("deferral budget needs a value"),
                        new DeferralBudgetExternalRefLengthRule(1000),
                        new DeferralBudgetUnitLengthRule(64),
                        new DeferralBudgetCodePrefixRule("Q"),
                        new DeferralBudgetDurationMinutesRangeRule(32, 3600))));
    }
}
