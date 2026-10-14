package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBatchRequiredLabelRule(String message) implements RollingCreditLineBatchRule {
    @Override
    public List<String> check(RollingCreditLineBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
