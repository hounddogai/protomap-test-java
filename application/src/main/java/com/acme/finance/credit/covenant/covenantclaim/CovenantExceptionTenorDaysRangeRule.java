package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public record CovenantExceptionTenorDaysRangeRule(int min, int max) implements CovenantExceptionRule {
    @Override
    public List<String> check(CovenantException item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
