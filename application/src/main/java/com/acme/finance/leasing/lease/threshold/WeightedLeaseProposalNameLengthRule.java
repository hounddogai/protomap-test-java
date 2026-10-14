package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseProposalNameLengthRule(int maxLength) implements WeightedLeaseProposalRule {
    @Override
    public List<String> check(WeightedLeaseProposal item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
