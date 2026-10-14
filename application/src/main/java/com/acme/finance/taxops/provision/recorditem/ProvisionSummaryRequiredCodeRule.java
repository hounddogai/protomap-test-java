package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSummaryRequiredCodeRule(String message) implements ProvisionSummaryRule {
    @Override
    public List<String> check(ProvisionSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
