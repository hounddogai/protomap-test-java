package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record TaxLotLedgerQuantityRangeRule(int min, int max) implements TaxLotLedgerRule {
    @Override
    public List<String> check(TaxLotLedger item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
