package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public record CommitmentWindowRequiredCodeRule(String message) implements CommitmentWindowRule {
    @Override
    public List<String> check(CommitmentWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
