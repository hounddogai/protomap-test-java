package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.Map;

public record CountryBankStatementReservationAdjuster(
        Map<String, Double> factors) implements BankStatementReservationFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BankStatementReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
