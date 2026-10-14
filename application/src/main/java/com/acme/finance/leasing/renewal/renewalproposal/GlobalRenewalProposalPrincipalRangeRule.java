package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalProposalPrincipalRangeRule(double min, double max) implements GlobalRenewalProposalRule {
    @Override
    public List<String> check(GlobalRenewalProposal item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
