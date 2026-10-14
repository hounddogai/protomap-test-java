package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public record CovenantLedgerValueDateRangeRule(int min, int max) implements CovenantLedgerRule {
    @Override
    public List<String> check(CovenantLedger item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
