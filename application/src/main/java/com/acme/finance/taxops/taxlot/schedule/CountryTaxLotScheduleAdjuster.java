package com.acme.finance.taxops.taxlot.schedule;

import java.util.Map;

public record CountryTaxLotScheduleAdjuster(Map<String, Double> factors) implements TaxLotScheduleFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(TaxLotSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
