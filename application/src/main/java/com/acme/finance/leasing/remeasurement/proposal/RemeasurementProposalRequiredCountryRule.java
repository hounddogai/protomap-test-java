package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementProposalRequiredCountryRule(String message) implements RemeasurementProposalRule {
    @Override
    public List<String> check(RemeasurementProposal item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
