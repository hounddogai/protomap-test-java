package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionQuotaRequiredLabelRule(String message) implements DistributionQuotaRule {
    @Override
    public List<String> check(DistributionQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
