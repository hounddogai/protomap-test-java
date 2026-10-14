package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationProposalCodePrefixRule(String prefix) implements AmortizationProposalRule {
    @Override
    public List<String> check(AmortizationProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
