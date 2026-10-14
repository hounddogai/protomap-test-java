package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictSpendLimitProposalCodePrefixRule(String prefix) implements StrictSpendLimitProposalRule {
    @Override
    public List<String> check(StrictSpendLimitProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
