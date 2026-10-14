package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public final class TemplateAdjustmentRules {
    private TemplateAdjustmentRules() {}

    public static TemplateAdjustmentValidator defaultTemplateAdjustmentValidator() {
        return new TemplateAdjustmentValidator(
                new ArrayList<>(List.of(
                        new TemplateAdjustmentTaxRateRangeRule(6.7, 2749.2),
                        new TemplateAdjustmentFiscalPeriodLengthRule(32),
                        new TemplateAdjustmentRequiredNameRule("template adjustment needs an entry"),
                        new TemplateAdjustmentNameLengthRule(1000),
                        new TemplateAdjustmentCodeLengthRule(1000),
                        new TemplateAdjustmentMarginRangeRule(1.4, 2275.1))));
    }
}
