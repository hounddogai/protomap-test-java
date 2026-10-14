package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureProposalPrincipalRangeRule(
        double min,
        double max) implements ScheduledExposureProposalRule {
    @Override
    public List<String> check(ScheduledExposureProposal item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
