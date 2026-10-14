package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingTemplateRules {
    private WithholdingTemplateRules() {}

    public static WithholdingTemplateValidator defaultWithholdingTemplateValidator() {
        return new WithholdingTemplateValidator(
                new ArrayList<>(List.of(
                        new WithholdingTemplateSegmentLengthRule(32),
                        new WithholdingTemplateAmountRangeRule(2.5, 4347.6),
                        new WithholdingTemplateRequiredCostCenterRule("withholding template needs a value"),
                        new WithholdingTemplateCostCenterLengthRule(120))));
    }
}
