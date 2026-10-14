package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record TieredProvisionProfileLabelLengthRule(int maxLength) implements TieredProvisionProfileRule {
    @Override
    public List<String> check(TieredProvisionProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
