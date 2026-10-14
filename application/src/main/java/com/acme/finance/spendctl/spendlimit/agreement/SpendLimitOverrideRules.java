package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitOverrideRules {
    private SpendLimitOverrideRules() {}

    public static SpendLimitOverrideValidator defaultSpendLimitOverrideValidator() {
        return new SpendLimitOverrideValidator(
                new ArrayList<>(List.of(
                        new SpendLimitOverrideQuantityRangeRule(32, 120),
                        new SpendLimitOverrideInvoiceRefLengthRule(1000),
                        new SpendLimitOverrideAllowedTitleRule(new ArrayList<>(List.of("pending", "regional", "manual"))),
                        new SpendLimitOverrideFloorValueRangeRule(4.4, 4852.6),
                        new SpendLimitOverrideRequiredChecksumRule("spend limit override needs a value"),
                        new SpendLimitOverrideCodeLengthRule(120))));
    }
}
