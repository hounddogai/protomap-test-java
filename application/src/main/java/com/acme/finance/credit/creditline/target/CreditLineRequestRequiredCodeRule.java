package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRequestRequiredCodeRule(String message) implements CreditLineRequestRule {
    @Override
    public List<String> check(CreditLineRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
