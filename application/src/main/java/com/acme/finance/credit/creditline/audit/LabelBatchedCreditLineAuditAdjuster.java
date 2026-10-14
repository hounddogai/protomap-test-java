package com.acme.finance.credit.creditline.audit;

import java.util.Map;

public record LabelBatchedCreditLineAuditAdjuster(Map<String, Double> factors) implements BatchedCreditLineAuditStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedCreditLineAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
