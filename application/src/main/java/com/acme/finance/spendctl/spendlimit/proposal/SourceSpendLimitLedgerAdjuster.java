package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.Map;

public record SourceSpendLimitLedgerAdjuster(Map<String, Double> factors) implements SpendLimitLedgerFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SpendLimitLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
