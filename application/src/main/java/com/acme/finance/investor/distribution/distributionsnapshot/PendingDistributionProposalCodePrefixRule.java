package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingDistributionProposalCodePrefixRule(String prefix) implements PendingDistributionProposalRule {
    @Override
    public List<String> check(PendingDistributionProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
