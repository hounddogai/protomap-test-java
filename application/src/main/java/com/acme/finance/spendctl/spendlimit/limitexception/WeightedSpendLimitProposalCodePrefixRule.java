package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedSpendLimitProposalCodePrefixRule(String prefix) implements WeightedSpendLimitProposalRule {
    @Override
    public List<String> check(WeightedSpendLimitProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
