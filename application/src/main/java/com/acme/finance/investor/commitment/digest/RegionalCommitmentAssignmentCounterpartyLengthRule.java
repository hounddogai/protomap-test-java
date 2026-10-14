package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalCommitmentAssignmentCounterpartyLengthRule(
        int maxLength) implements RegionalCommitmentAssignmentRule {
    @Override
    public List<String> check(RegionalCommitmentAssignment item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
