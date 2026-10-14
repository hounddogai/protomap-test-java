package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRuleCodeLengthRule(int maxLength) implements CreditLineRuleRule {
    @Override
    public List<String> check(CreditLineRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
