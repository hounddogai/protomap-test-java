package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureBundleRequiredCategoryRule(String message) implements TieredExposureBundleRule {
    @Override
    public List<String> check(TieredExposureBundle item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
