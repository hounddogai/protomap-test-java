package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallTemplateRules {
    private CapitalCallTemplateRules() {}

    public static CapitalCallTemplateValidator defaultCapitalCallTemplateValidator() {
        return new CapitalCallTemplateValidator(
                new ArrayList<>(List.of(
                        new CapitalCallTemplateFiscalPeriodLengthRule(1000),
                        new CapitalCallTemplateMinimumRangeRule(5.5, 2513.6),
                        new CapitalCallTemplateBudgetRangeRule(1.7, 2724.2),
                        new CapitalCallTemplateApprovedGuardRule(86400),
                        new CapitalCallTemplateRequiredExternalRefRule("capital call template needs a value"))));
    }
}
