package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionExceptionRequiredTitleRule(String message) implements CappedProvisionExceptionRule {
    @Override
    public List<String> check(CappedProvisionException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
