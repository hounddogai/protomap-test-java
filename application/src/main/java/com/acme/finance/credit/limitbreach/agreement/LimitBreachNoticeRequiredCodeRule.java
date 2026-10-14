package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachNoticeRequiredCodeRule(String message) implements LimitBreachNoticeRule {
    @Override
    public List<String> check(LimitBreachNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
