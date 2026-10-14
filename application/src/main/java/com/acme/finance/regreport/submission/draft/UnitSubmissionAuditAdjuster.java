package com.acme.finance.regreport.submission.draft;

import java.util.Map;

public record UnitSubmissionAuditAdjuster(Map<String, Double> factors) implements SubmissionAuditFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(SubmissionAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
