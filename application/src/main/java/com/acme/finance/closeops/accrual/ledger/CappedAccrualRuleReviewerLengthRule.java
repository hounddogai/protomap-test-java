package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedAccrualRuleReviewerLengthRule(int maxLength) implements CappedAccrualRuleRule {
    @Override
    public List<String> check(CappedAccrualRule item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
