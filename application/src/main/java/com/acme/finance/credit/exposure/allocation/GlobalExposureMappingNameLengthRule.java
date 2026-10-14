package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record GlobalExposureMappingNameLengthRule(int maxLength) implements GlobalExposureMappingRule {
    @Override
    public List<String> check(GlobalExposureMapping item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
