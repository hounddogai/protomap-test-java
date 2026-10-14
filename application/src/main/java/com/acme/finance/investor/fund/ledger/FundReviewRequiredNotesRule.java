package com.acme.finance.investor.fund.ledger;

import java.util.ArrayList;
import java.util.List;

public record FundReviewRequiredNotesRule(String message) implements FundReviewRule {
    @Override
    public List<String> check(FundReview item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
