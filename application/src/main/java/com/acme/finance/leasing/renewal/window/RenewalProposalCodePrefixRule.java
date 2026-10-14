package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalProposalCodePrefixRule(String prefix) implements RenewalProposalRule {
    @Override
    public List<String> check(RenewalProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
