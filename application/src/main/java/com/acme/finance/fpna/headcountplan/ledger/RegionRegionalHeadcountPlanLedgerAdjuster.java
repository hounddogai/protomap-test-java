package com.acme.finance.fpna.headcountplan.ledger;

import java.util.Map;

public record RegionRegionalHeadcountPlanLedgerAdjuster(
        Map<String, Double> factors) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
