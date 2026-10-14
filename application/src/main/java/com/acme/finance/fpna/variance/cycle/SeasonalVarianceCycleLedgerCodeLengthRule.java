package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalVarianceCycleLedgerCodeLengthRule(int maxLength) implements SeasonalVarianceCycleRule {
    @Override
    public List<String> check(SeasonalVarianceCycle item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
