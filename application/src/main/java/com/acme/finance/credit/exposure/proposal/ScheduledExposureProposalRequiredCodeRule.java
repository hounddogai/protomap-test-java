package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureProposalRequiredCodeRule(String message) implements ScheduledExposureProposalRule {
    @Override
    public List<String> check(ScheduledExposureProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
