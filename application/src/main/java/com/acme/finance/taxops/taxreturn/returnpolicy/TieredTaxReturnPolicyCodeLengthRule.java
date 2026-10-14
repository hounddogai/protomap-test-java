package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxReturnPolicyCodeLengthRule(int maxLength) implements TieredTaxReturnPolicyRule {
    @Override
    public List<String> check(TieredTaxReturnPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
