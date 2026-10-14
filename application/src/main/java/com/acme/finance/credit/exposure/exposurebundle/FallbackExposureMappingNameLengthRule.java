package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureMappingNameLengthRule(int maxLength) implements FallbackExposureMappingRule {
    @Override
    public List<String> check(FallbackExposureMapping item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
