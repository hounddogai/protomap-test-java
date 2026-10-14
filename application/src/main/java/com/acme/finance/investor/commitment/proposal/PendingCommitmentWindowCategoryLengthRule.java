package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentWindowCategoryLengthRule(int maxLength) implements PendingCommitmentWindowRule {
    @Override
    public List<String> check(PendingCommitmentWindow item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
