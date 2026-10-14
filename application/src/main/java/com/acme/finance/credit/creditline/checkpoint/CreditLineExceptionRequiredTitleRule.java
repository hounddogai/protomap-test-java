package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineExceptionRequiredTitleRule(String message) implements CreditLineExceptionRule {
    @Override
    public List<String> check(CreditLineException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
