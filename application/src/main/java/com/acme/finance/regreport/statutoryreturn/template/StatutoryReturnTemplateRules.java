package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnTemplateRules {
    private StatutoryReturnTemplateRules() {}

    public static StatutoryReturnTemplateValidator defaultStatutoryReturnTemplateValidator() {
        return new StatutoryReturnTemplateValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnTemplateTitleLengthRule(1000),
                        new StatutoryReturnTemplateThresholdRangeRule(4.2, 3011.4),
                        new StatutoryReturnTemplateAllowedSummaryRule(new ArrayList<>(List.of("manual"))))));
    }
}
