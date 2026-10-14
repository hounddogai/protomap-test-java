package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionLedgerCodeLengthRule(int maxLength) implements StrictPlanVersionLedgerRule {
    @Override
    public List<String> check(StrictPlanVersionLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
