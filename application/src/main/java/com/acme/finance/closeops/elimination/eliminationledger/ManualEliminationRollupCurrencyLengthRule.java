package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record ManualEliminationRollupCurrencyLengthRule(int maxLength) implements ManualEliminationRollupRule {
    @Override
    public List<String> check(ManualEliminationRollup item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
