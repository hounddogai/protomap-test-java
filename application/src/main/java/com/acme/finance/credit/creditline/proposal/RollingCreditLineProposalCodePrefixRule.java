package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingCreditLineProposalCodePrefixRule(String prefix) implements RollingCreditLineProposalRule {
    @Override
    public List<String> check(RollingCreditLineProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
