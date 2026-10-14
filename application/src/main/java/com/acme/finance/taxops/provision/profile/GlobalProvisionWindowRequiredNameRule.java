package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionWindowRequiredNameRule(String message) implements GlobalProvisionWindowRule {
    @Override
    public List<String> check(GlobalProvisionWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
