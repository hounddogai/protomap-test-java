package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record CommitmentClaimRequiredCodeRule(String message) implements CommitmentClaimRule {
    @Override
    public List<String> check(CommitmentClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
