package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RatingLedgerCodeLengthRule(int maxLength) implements RatingLedgerRule {
    @Override
    public List<String> check(RatingLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
