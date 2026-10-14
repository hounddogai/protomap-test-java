package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAgreementRequiredNameRule(String message) implements RollingProvisionAgreementRule {
    @Override
    public List<String> check(RollingProvisionAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
