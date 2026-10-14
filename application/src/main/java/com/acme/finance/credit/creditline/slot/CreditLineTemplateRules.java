package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineTemplateRules {
    private CreditLineTemplateRules() {}

    public static CreditLineTemplateValidator defaultCreditLineTemplateValidator() {
        return new CreditLineTemplateValidator(
                new ArrayList<>(List.of(
                        new CreditLineTemplateCodeLengthRule(16),
                        new CreditLineTemplateRequiredNameRule("credit line template needs a value"),
                        new CreditLineTemplateRequiredCodeRule("credit line template needs a value"),
                        new CreditLineTemplateCodePrefixRule("OPS"),
                        new CreditLineTemplateRequiredPhoneRule("credit line template needs a value"),
                        new CreditLineTemplateNameLengthRule(80))));
    }
}
