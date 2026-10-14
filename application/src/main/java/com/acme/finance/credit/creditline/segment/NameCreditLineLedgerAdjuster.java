package com.acme.finance.credit.creditline.segment;

import java.util.Map;

public record NameCreditLineLedgerAdjuster(Map<String, Double> factors) implements CreditLineLedgerFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CreditLineLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
