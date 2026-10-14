package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public final class AccrualTemplateRules {
    private AccrualTemplateRules() {}

    public static AccrualTemplateValidator defaultAccrualTemplateValidator() {
        return new AccrualTemplateValidator(
                new ArrayList<>(List.of(
                        new AccrualTemplateRequiredCodeRule("accrual template needs an entry"),
                        new AccrualTemplateCodePrefixRule("Q"),
                        new AccrualTemplateTagsLimitRule(64, new ArrayList<>()),
                        new AccrualTemplateNameLengthRule(3600))));
    }
}
