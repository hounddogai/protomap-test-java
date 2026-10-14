package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementProposalCodeLengthRule(int maxLength) implements PendingRemeasurementProposalRule {
    @Override
    public List<String> check(PendingRemeasurementProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
