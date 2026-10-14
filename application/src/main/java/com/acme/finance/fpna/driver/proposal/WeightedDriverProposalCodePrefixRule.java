package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedDriverProposalCodePrefixRule(String prefix) implements WeightedDriverProposalRule {
    @Override
    public List<String> check(WeightedDriverProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
