package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallThresholdRequiredCounterpartyRule(String message) implements CapitalCallThresholdRule {
    @Override
    public List<String> check(CapitalCallThreshold item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
