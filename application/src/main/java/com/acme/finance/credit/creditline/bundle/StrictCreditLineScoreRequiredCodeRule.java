package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictCreditLineScoreRequiredCodeRule(String message) implements StrictCreditLineScoreRule {
    @Override
    public List<String> check(StrictCreditLineScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
