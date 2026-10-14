package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record FilingTargetNameLengthRule(int maxLength) implements FilingTargetRule {
    @Override
    public List<String> check(FilingTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
