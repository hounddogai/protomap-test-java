package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ExposureTemplateRequiredNameRule(String message) implements ExposureTemplateRule {
    @Override
    public List<String> check(ExposureTemplate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
