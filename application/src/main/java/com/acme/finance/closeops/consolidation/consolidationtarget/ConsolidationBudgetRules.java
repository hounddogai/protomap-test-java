package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationBudgetRules {
    private ConsolidationBudgetRules() {}

    public static ConsolidationBudgetValidator defaultConsolidationBudgetValidator() {
        return new ConsolidationBudgetValidator(
                new ArrayList<>(List.of(
                        new ConsolidationBudgetRequiredCostCenterRule("consolidation budget needs this field"),
                        new ConsolidationBudgetNameLengthRule(1000),
                        new ConsolidationBudgetAllowedNameRule(new ArrayList<>(List.of("manual", "lenient"))),
                        new ConsolidationBudgetCodePrefixRule("OPS"),
                        new ConsolidationBudgetContactEmailLengthRule(32),
                        new ConsolidationBudgetCostCenterLengthRule(255))));
    }
}
