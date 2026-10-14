package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentWindowRequiredCounterpartyRule(String message) implements PendingCommitmentWindowRule {
    @Override
    public List<String> check(PendingCommitmentWindow item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
