package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public record ExposureMappingDescriptionLengthRule(int maxLength) implements ExposureMappingRule {
    @Override
    public List<String> check(ExposureMapping item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
