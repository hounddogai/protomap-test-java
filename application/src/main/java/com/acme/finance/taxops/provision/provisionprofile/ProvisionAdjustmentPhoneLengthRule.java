package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAdjustmentPhoneLengthRule(int maxLength) implements ProvisionAdjustmentRule {
    @Override
    public List<String> check(ProvisionAdjustment item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
