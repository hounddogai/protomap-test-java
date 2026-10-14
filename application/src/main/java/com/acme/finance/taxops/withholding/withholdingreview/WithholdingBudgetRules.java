package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingBudgetRules {
    private WithholdingBudgetRules() {}

    public static WithholdingBudgetValidator defaultWithholdingBudgetValidator() {
        return new WithholdingBudgetValidator(
                new ArrayList<>(List.of(
                        new WithholdingBudgetArchivedGuardRule(1.4),
                        new WithholdingBudgetFloorValueRangeRule(7.4, 4762.1),
                        new WithholdingBudgetQuantityRangeRule(16, 3600),
                        new WithholdingBudgetOwnerIdLengthRule(86400),
                        new WithholdingBudgetTitleLengthRule(80))));
    }
}
