package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionProfileRequiredTitleRule(String message) implements PendingProvisionProfileRule {
    @Override
    public List<String> check(PendingProvisionProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
