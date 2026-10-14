package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public final class DeferralWindowRules {
    private DeferralWindowRules() {}

    public static DeferralWindowValidator defaultDeferralWindowValidator() {
        return new DeferralWindowValidator(
                new ArrayList<>(List.of(
                        new DeferralWindowCodeLengthRule(3600),
                        new DeferralWindowCostRangeRule(1.9, 3205.4),
                        new DeferralWindowApprovedGuardRule(80),
                        new DeferralWindowCurrencyLengthRule(80),
                        new DeferralWindowCodePrefixRule("OPS"),
                        new DeferralWindowRequiredCurrencyRule("deferral window needs a value"))));
    }
}
