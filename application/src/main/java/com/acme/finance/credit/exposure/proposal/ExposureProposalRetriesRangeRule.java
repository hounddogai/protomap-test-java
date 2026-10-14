package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ExposureProposalRetriesRangeRule(int min, int max) implements ExposureProposalRule {
    @Override
    public List<String> check(ExposureProposal item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
