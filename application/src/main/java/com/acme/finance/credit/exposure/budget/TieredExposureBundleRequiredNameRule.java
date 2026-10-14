package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureBundleRequiredNameRule(String message) implements TieredExposureBundleRule {
    @Override
    public List<String> check(TieredExposureBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
