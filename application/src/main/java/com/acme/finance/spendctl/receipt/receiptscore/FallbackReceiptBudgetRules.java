package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReceiptBudgetRules {
    private FallbackReceiptBudgetRules() {}

    public static FallbackReceiptBudgetValidator defaultFallbackReceiptBudgetValidator() {
        return new FallbackReceiptBudgetValidator(
                new ArrayList<>(List.of(
                        new FallbackReceiptBudgetCapacityRangeRule(16, 3600),
                        new FallbackReceiptBudgetLabelLengthRule(3600),
                        new FallbackReceiptBudgetFloorValueRangeRule(4.4, 4287.2))));
    }
}
