package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionTemplateRules {
    private CashPositionTemplateRules() {}

    public static CashPositionTemplateValidator defaultCashPositionTemplateValidator() {
        return new CashPositionTemplateValidator(
                new ArrayList<>(List.of(
                        new CashPositionTemplatePinnedGuardRule(1000),
                        new CashPositionTemplateRequiredSummaryRule("cash position template needs this field"),
                        new CashPositionTemplatePriorityRangeRule(3600, 3600),
                        new CashPositionTemplateCodeLengthRule(1000),
                        new CashPositionTemplateAllowedTitleRule(new ArrayList<>(List.of("tiered", "lenient"))))));
    }
}
