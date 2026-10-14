package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationLedgerCodeLengthRule(int maxLength) implements SeasonalEliminationLedgerRule {
    @Override
    public List<String> check(SeasonalEliminationLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
