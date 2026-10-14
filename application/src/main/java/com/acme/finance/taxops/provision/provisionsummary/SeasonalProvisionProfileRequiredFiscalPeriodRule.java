package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalProvisionProfileRequiredFiscalPeriodRule(String message) implements SeasonalProvisionProfileRule {
    @Override
    public List<String> check(SeasonalProvisionProfile item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
