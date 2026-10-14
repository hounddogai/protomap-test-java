package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAuditRequiredFiscalPeriodRule(String message) implements ProvisionAuditRule {
    @Override
    public List<String> check(ProvisionAudit item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
