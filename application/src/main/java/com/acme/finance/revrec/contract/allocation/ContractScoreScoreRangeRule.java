package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ContractScoreScoreRangeRule(double min, double max) implements ContractScoreRule {
    @Override
    public List<String> check(ContractScore item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
