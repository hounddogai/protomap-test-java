package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionCycleCodeLengthRule(int maxLength) implements PendingProvisionCycleRule {
    @Override
    public List<String> check(PendingProvisionCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
