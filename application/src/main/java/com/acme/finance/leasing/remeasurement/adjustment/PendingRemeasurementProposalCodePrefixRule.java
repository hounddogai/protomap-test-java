package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingRemeasurementProposalCodePrefixRule(String prefix) implements PendingRemeasurementProposalRule {
    @Override
    public List<String> check(PendingRemeasurementProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
