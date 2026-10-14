package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAgreementFloorValueRangeRule(double min, double max) implements ProvisionAgreementRule {
    @Override
    public List<String> check(ProvisionAgreement item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
