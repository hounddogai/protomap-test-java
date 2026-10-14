package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationQuotaRequiredFiscalPeriodRule(String message) implements EliminationQuotaRule {
    @Override
    public List<String> check(EliminationQuota item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
