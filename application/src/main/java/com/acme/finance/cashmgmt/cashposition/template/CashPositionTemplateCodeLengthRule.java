package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTemplateCodeLengthRule(int maxLength) implements CashPositionTemplateRule {
    @Override
    public List<String> check(CashPositionTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
