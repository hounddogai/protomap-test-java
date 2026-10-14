package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentGroupRequiredCodeRule(String message) implements CommitmentGroupRule {
    @Override
    public List<String> check(CommitmentGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
