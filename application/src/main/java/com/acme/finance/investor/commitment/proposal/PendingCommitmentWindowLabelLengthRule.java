package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentWindowLabelLengthRule(int maxLength) implements PendingCommitmentWindowRule {
    @Override
    public List<String> check(PendingCommitmentWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
