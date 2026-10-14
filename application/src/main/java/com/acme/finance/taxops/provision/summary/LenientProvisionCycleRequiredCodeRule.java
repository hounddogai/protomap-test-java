package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record LenientProvisionCycleRequiredCodeRule(String message) implements LenientProvisionCycleRule {
    @Override
    public List<String> check(LenientProvisionCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
