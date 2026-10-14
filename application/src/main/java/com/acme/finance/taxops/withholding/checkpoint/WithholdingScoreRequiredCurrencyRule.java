package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScoreRequiredCurrencyRule(String message) implements WithholdingScoreRule {
    @Override
    public List<String> check(WithholdingScore item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
