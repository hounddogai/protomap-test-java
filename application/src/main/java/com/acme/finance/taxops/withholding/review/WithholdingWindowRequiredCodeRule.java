package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingWindowRequiredCodeRule(String message) implements WithholdingWindowRule {
    @Override
    public List<String> check(WithholdingWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
