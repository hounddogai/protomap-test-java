package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingEstimateRequiredCounterpartyRule(String message) implements RegionalBillingEstimateRule {
    @Override
    public List<String> check(RegionalBillingEstimate item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
