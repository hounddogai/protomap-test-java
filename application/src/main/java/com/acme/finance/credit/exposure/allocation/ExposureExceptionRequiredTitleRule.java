package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureExceptionRequiredTitleRule(String message) implements ExposureExceptionRule {
    @Override
    public List<String> check(ExposureException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
