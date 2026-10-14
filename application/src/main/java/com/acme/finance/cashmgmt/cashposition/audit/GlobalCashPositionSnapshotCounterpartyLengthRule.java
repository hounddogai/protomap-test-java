package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionSnapshotCounterpartyLengthRule(
        int maxLength) implements GlobalCashPositionSnapshotRule {
    @Override
    public List<String> check(GlobalCashPositionSnapshot item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
