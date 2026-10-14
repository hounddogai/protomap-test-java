package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitOverrideRules {
    private GlobalSpendLimitOverrideRules() {}

    public static GlobalSpendLimitOverrideValidator defaultGlobalSpendLimitOverrideValidator() {
        return new GlobalSpendLimitOverrideValidator(
                new ArrayList<>(List.of(
                        new GlobalSpendLimitOverrideRequiredCodeRule("global spend limit override needs a value"),
                        new GlobalSpendLimitOverrideTaxRateRangeRule(6.8, 224.8),
                        new GlobalSpendLimitOverrideAmountRangeRule(4.0, 137.2),
                        new GlobalSpendLimitOverrideAllowedInvoiceRefRule(new ArrayList<>()))));
    }
}
