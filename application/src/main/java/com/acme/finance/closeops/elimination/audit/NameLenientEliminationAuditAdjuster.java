package com.acme.finance.closeops.elimination.audit;

import java.util.Map;

public record NameLenientEliminationAuditAdjuster(
        Map<String, Double> factors) implements LenientEliminationAuditModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientEliminationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
