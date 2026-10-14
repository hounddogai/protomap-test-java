package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record AmortizationTemplateExternalRefLengthRule(int maxLength) implements AmortizationTemplateRule {
    @Override
    public List<String> check(AmortizationTemplate item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
