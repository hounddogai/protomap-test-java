package com.acme.finance.leasing.lease.agreement;

import java.util.Map;

public record NameLeaseAgreementAdjuster(Map<String, Double> factors) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
