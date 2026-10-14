package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public final class FundPlanRules {
    private FundPlanRules() {}

    public static FundPlanValidator defaultFundPlanValidator() {
        return new FundPlanValidator(
                new ArrayList<>(List.of(
                        new FundPlanCodePrefixRule("OPS"),
                        new FundPlanAllowedFiscalPeriodRule(new ArrayList<>(List.of("strict", "primary"))),
                        new FundPlanRequiredLocaleRule("fund plan needs an entry"),
                        new FundPlanQuantityRangeRule(80, 255),
                        new FundPlanCodeLengthRule(3600),
                        new FundPlanRequiredLabelRule("fund plan needs an entry"))));
    }
}
