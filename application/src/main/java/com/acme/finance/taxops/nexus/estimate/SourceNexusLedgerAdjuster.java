package com.acme.finance.taxops.nexus.estimate;

import java.util.Map;

public record SourceNexusLedgerAdjuster(Map<String, Double> factors) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
