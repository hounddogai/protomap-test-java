package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record CovenantBatchUnitLengthRule(int maxLength) implements CovenantBatchRule {
    @Override
    public List<String> check(CovenantBatch item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
