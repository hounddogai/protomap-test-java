package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionLedgerNameLengthRule(int maxLength) implements PlanVersionLedgerRule {
    @Override
    public List<String> check(PlanVersionLedger item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
