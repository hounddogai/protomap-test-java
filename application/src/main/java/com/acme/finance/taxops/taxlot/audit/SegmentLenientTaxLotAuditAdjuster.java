package com.acme.finance.taxops.taxlot.audit;

import java.util.Map;

public record SegmentLenientTaxLotAuditAdjuster(Map<String, Double> factors) implements LenientTaxLotAuditAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LenientTaxLotAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
