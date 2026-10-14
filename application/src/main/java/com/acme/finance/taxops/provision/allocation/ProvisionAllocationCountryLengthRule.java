package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAllocationCountryLengthRule(int maxLength) implements ProvisionAllocationRule {
    @Override
    public List<String> check(ProvisionAllocation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
