package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record NavQuotaRequiredFiscalPeriodRule(String message) implements NavQuotaRule {
    @Override
    public List<String> check(NavQuota item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
