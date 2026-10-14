package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualTargetCounterpartyLengthRule(int maxLength) implements StrictAccrualTargetRule {
    @Override
    public List<String> check(StrictAccrualTarget item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
