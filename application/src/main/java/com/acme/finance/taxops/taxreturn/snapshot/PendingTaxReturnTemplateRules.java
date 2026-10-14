package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxReturnTemplateRules {
    private PendingTaxReturnTemplateRules() {}

    public static PendingTaxReturnTemplateValidator defaultPendingTaxReturnTemplateValidator() {
        return new PendingTaxReturnTemplateValidator(
                new ArrayList<>(List.of(
                        new PendingTaxReturnTemplateRequiredCodeRule("pending tax return template needs an entry"),
                        new PendingTaxReturnTemplateLimitRangeRule(64, 255),
                        new PendingTaxReturnTemplateUpdatedAtRangeRule(32, 86400),
                        new PendingTaxReturnTemplateTitleLengthRule(120),
                        new PendingTaxReturnTemplateCodePrefixRule("OPS"),
                        new PendingTaxReturnTemplateRequiredTitleRule("pending tax return template needs this field"))));
    }
}
