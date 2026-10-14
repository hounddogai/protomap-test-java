package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionBudgetRequiredCountryRule(String message) implements ProvisionBudgetRule {
    @Override
    public List<String> check(ProvisionBudget item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
