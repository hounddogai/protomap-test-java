package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.Map;

public record CountryLegacyHeadcountPlanLedgerAdjuster(
        Map<String, Double> factors) implements LegacyHeadcountPlanLedgerStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LegacyHeadcountPlanLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
