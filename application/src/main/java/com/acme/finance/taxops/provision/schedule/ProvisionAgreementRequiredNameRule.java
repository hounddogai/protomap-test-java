package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAgreementRequiredNameRule(String message) implements ProvisionAgreementRule {
    @Override
    public List<String> check(ProvisionAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
