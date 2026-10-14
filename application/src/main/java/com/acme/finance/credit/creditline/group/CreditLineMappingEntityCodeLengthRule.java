package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMappingEntityCodeLengthRule(int maxLength) implements CreditLineMappingRule {
    @Override
    public List<String> check(CreditLineMapping item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
