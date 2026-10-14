package com.acme.finance.leasing.rightofuse.digest;

import java.util.Map;

public record LabelManualRightOfUseAuditAdjuster(Map<String, Double> factors) implements ManualRightOfUseAuditFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualRightOfUseAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
