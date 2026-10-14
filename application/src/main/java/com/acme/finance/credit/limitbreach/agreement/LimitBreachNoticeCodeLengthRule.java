package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachNoticeCodeLengthRule(int maxLength) implements LimitBreachNoticeRule {
    @Override
    public List<String> check(LimitBreachNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
