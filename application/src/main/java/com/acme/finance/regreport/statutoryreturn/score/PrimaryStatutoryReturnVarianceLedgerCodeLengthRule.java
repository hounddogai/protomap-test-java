package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStatutoryReturnVarianceLedgerCodeLengthRule(
        int maxLength) implements PrimaryStatutoryReturnVarianceRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnVariance item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
