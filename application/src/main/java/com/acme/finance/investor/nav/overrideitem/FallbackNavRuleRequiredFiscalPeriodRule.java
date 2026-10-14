package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavRuleRequiredFiscalPeriodRule(String message) implements FallbackNavRuleRule {
    @Override
    public List<String> check(FallbackNavRule item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
