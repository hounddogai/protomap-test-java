package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBaselineRequiredCodeRule(String message) implements CreditLineBaselineRule {
    @Override
    public List<String> check(CreditLineBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
