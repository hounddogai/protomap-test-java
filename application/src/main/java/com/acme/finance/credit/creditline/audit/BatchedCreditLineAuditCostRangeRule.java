package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineAuditCostRangeRule(double min, double max) implements BatchedCreditLineAuditRule {
    @Override
    public List<String> check(BatchedCreditLineAudit item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
