package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentScoreRequiredCodeRule(String message) implements CommitmentScoreRule {
    @Override
    public List<String> check(CommitmentScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
