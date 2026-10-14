package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedExposureBundleRequiredCodeRule(String message) implements BatchedExposureBundleRule {
    @Override
    public List<String> check(BatchedExposureBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
