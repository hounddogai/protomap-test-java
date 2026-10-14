package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantRecordAmountRangeRule(double min, double max) implements CovenantRecordRule {
    @Override
    public List<String> check(CovenantRecord item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
