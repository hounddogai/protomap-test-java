package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record ExposureEntryRequiredEntityCodeRule(String message) implements ExposureEntryRule {
    @Override
    public List<String> check(ExposureEntry item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
