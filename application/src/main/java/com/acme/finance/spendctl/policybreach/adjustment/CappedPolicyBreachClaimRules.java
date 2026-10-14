package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class CappedPolicyBreachClaimRules {
    private CappedPolicyBreachClaimRules() {}

    public static CappedPolicyBreachClaimValidator defaultCappedPolicyBreachClaimValidator() {
        return new CappedPolicyBreachClaimValidator(
                new ArrayList<>(List.of(
                        new CappedPolicyBreachClaimCurrencyLengthRule(16),
                        new CappedPolicyBreachClaimRequiredCurrencyRule("capped policy breach claim needs a value"),
                        new CappedPolicyBreachClaimGraceDaysRangeRule(80, 120),
                        new CappedPolicyBreachClaimRequiredCodeRule("capped policy breach claim needs a value"),
                        new CappedPolicyBreachClaimRequiredChecksumRule("capped policy breach claim needs this field"),
                        new CappedPolicyBreachClaimChecksumLengthRule(16))));
    }
}
