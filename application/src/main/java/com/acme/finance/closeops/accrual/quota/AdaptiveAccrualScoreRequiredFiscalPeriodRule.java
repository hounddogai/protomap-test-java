package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualScoreRequiredFiscalPeriodRule(String message) implements AdaptiveAccrualScoreRule {
    @Override
    public List<String> check(AdaptiveAccrualScore item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
