package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record CommitmentTargetRequiredTitleRule(String message) implements CommitmentTargetRule {
    @Override
    public List<String> check(CommitmentTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
