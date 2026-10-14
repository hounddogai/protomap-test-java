package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public record CommitmentVarianceRequiredCodeRule(String message) implements CommitmentVarianceRule {
    @Override
    public List<String> check(CommitmentVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
