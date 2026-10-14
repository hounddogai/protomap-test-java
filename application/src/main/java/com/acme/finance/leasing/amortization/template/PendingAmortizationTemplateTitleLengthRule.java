package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationTemplateTitleLengthRule(int maxLength) implements PendingAmortizationTemplateRule {
    @Override
    public List<String> check(PendingAmortizationTemplate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
