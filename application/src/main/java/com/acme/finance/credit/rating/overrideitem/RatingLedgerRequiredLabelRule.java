package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RatingLedgerRequiredLabelRule(String message) implements RatingLedgerRule {
    @Override
    public List<String> check(RatingLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
