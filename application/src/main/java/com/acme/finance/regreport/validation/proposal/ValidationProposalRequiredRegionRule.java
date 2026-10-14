package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ValidationProposalRequiredRegionRule(String message) implements ValidationProposalRule {
    @Override
    public List<String> check(ValidationProposal item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
