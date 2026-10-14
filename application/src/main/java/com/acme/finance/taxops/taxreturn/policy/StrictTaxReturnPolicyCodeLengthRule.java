package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPolicyCodeLengthRule(int maxLength) implements StrictTaxReturnPolicyRule {
    @Override
    public List<String> check(StrictTaxReturnPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
