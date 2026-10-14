package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalProvisionProfileLabelLengthRule(int maxLength) implements SeasonalProvisionProfileRule {
    @Override
    public List<String> check(SeasonalProvisionProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
