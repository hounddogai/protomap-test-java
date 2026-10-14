package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementProposalRequiredTitleRule(
        String message) implements PendingRemeasurementProposalRule {
    @Override
    public List<String> check(PendingRemeasurementProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
