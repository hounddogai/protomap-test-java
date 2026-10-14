package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAdjustmentRequiredCodeRule(String message) implements CreditLineAdjustmentRule {
    @Override
    public List<String> check(CreditLineAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
