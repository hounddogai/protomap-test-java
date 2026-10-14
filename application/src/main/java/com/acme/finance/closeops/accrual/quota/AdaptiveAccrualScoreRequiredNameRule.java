package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualScoreRequiredNameRule(String message) implements AdaptiveAccrualScoreRule {
    @Override
    public List<String> check(AdaptiveAccrualScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
