package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralProposalCodePrefixRule(String prefix) implements DeferralProposalRule {
    @Override
    public List<String> check(DeferralProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
