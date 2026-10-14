package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolAgreementRequiredLabelRule(String message) implements WeightedPoolAgreementRule {
    @Override
    public List<String> check(WeightedPoolAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
