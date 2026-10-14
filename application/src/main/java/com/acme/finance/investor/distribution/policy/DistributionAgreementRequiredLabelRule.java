package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record DistributionAgreementRequiredLabelRule(String message) implements DistributionAgreementRule {
    @Override
    public List<String> check(DistributionAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
