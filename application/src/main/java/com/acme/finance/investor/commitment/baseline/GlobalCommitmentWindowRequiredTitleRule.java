package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentWindowRequiredTitleRule(String message) implements GlobalCommitmentWindowRule {
    @Override
    public List<String> check(GlobalCommitmentWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
