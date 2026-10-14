package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionWindowRequiredCodeRule(String message) implements GlobalProvisionWindowRule {
    @Override
    public List<String> check(GlobalProvisionWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
