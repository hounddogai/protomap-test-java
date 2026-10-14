package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.Map;

public record CountryGlobalRenewalProposalAdjuster(
        Map<String, Double> factors) implements GlobalRenewalProposalAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalRenewalProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
