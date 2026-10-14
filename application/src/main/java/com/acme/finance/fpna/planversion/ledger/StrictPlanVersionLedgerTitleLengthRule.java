package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionLedgerTitleLengthRule(int maxLength) implements StrictPlanVersionLedgerRule {
    @Override
    public List<String> check(StrictPlanVersionLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
