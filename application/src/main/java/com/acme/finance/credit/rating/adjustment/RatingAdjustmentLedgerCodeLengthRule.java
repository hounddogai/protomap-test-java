package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RatingAdjustmentLedgerCodeLengthRule(int maxLength) implements RatingAdjustmentRule {
    @Override
    public List<String> check(RatingAdjustment item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
