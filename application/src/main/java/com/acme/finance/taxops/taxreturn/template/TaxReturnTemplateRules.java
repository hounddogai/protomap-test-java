package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnTemplateRules {
    private TaxReturnTemplateRules() {}

    public static TaxReturnTemplateValidator defaultTaxReturnTemplateValidator() {
        return new TaxReturnTemplateValidator(
                new ArrayList<>(List.of(
                        new TaxReturnTemplateVersionRangeRule(80, 3600),
                        new TaxReturnTemplateRequiredCodeRule("tax return template needs an entry"),
                        new TaxReturnTemplateRequiredCostCenterRule("tax return template needs an entry"),
                        new TaxReturnTemplateCodePrefixRule("Q"),
                        new TaxReturnTemplateSequenceRangeRule(80, 80),
                        new TaxReturnTemplateCurrencyLengthRule(255))));
    }
}
