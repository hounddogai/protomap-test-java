package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record LenientProvisionCycleNameLengthRule(int maxLength) implements LenientProvisionCycleRule {
    @Override
    public List<String> check(LenientProvisionCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
