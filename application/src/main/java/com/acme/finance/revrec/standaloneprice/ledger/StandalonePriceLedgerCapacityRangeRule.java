package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceLedgerCapacityRangeRule(int min, int max) implements StandalonePriceLedgerRule {
    @Override
    public List<String> check(StandalonePriceLedger item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
