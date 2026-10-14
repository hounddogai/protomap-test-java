package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public final class TemplateSummaryRules {
    private TemplateSummaryRules() {}

    public static TemplateSummaryValidator defaultTemplateSummaryValidator() {
        return new TemplateSummaryValidator(
                new ArrayList<>(List.of(
                        new TemplateSummaryRequiredCostCenterRule("template summary needs an entry"),
                        new TemplateSummaryUnitLengthRule(16),
                        new TemplateSummaryCodeLengthRule(32),
                        new TemplateSummaryArchivedGuardRule(32))));
    }
}
