package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record ExposureRequestRequiredLabelRule(String message) implements ExposureRequestRule {
    @Override
    public List<String> check(ExposureRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
