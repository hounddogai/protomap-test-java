package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record ManualPoolScoreLedgerCodeLengthRule(int maxLength) implements ManualPoolScoreRule {
    @Override
    public List<String> check(ManualPoolScore item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
