package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ExposureProposalRequiredLabelRule(String message) implements ExposureProposalRule {
    @Override
    public List<String> check(ExposureProposal item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
