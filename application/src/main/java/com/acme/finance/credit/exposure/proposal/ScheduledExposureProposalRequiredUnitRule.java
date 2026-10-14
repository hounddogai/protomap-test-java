package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureProposalRequiredUnitRule(String message) implements ScheduledExposureProposalRule {
    @Override
    public List<String> check(ScheduledExposureProposal item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
