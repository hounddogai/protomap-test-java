package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineExceptionRequiredCodeRule(String message) implements CreditLineExceptionRule {
    @Override
    public List<String> check(CreditLineException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
