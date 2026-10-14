package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseProposalChecksumLengthRule(int maxLength) implements WeightedLeaseProposalRule {
    @Override
    public List<String> check(WeightedLeaseProposal item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
