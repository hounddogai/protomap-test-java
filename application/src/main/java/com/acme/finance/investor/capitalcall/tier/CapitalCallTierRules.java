package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallTierRules {
    private CapitalCallTierRules() {}

    public static CapitalCallTierValidator defaultCapitalCallTierValidator() {
        return new CapitalCallTierValidator(
                new ArrayList<>(List.of(
                        new CapitalCallTierCounterpartyLengthRule(16),
                        new CapitalCallTierRequiredCostCenterRule("capital call tier needs a value"),
                        new CapitalCallTierCodePrefixRule("OPS"))));
    }
}
