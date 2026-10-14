package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalProvisionExceptionRequiredCodeRule(String message) implements RegionalProvisionExceptionRule {
    @Override
    public List<String> check(RegionalProvisionException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
