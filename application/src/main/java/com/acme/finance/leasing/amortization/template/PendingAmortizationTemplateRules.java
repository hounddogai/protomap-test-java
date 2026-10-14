package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public final class PendingAmortizationTemplateRules {
    private PendingAmortizationTemplateRules() {}

    public static PendingAmortizationTemplateValidator defaultPendingAmortizationTemplateValidator() {
        return new PendingAmortizationTemplateValidator(
                new ArrayList<>(List.of(
                        new PendingAmortizationTemplateTitleLengthRule(255),
                        new PendingAmortizationTemplateVersionRangeRule(64, 64),
                        new PendingAmortizationTemplateExposureRangeRule(1.1, 1827.6),
                        new PendingAmortizationTemplateRatioRangeRule(10.0, 3121.4))));
    }
}
