package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record AmortizationPolicyCodeLengthRule(int maxLength) implements AmortizationPolicyRule {
    @Override
    public List<String> check(AmortizationPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
