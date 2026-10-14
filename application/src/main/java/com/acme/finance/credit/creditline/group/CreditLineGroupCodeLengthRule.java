package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineGroupCodeLengthRule(int maxLength) implements CreditLineGroupRule {
    @Override
    public List<String> check(CreditLineGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
