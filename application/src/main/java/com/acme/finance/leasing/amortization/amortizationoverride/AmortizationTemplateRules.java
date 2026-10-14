package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationTemplateRules {
    private AmortizationTemplateRules() {}

    public static AmortizationTemplateValidator defaultAmortizationTemplateValidator() {
        return new AmortizationTemplateValidator(
                new ArrayList<>(List.of(
                        new AmortizationTemplateCodeLengthRule(16),
                        new AmortizationTemplateRequiredUnitRule("amortization template needs an entry"),
                        new AmortizationTemplateRequiredCodeRule("amortization template needs this field"),
                        new AmortizationTemplateLabelLengthRule(16),
                        new AmortizationTemplateExternalRefLengthRule(32))));
    }
}
