package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingProposalCodePrefixRule(String prefix) implements BillingProposalRule {
    @Override
    public List<String> check(BillingProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
