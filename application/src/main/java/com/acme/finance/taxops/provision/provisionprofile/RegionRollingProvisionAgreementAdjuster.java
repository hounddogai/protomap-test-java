package com.acme.finance.taxops.provision.provisionprofile;

import java.util.Map;

public record RegionRollingProvisionAgreementAdjuster(
        Map<String, Double> factors) implements RollingProvisionAgreementModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RollingProvisionAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
