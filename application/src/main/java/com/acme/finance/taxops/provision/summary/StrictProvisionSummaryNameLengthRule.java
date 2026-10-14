package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictProvisionSummaryNameLengthRule(int maxLength) implements StrictProvisionSummaryRule {
    @Override
    public List<String> check(StrictProvisionSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
