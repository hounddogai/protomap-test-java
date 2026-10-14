package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionBudgetNameLengthRule(int maxLength) implements ProvisionBudgetRule {
    @Override
    public List<String> check(ProvisionBudget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
