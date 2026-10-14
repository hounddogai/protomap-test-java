package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureBundleRequiredCountryRule(String message) implements ExposureBundleRule {
    @Override
    public List<String> check(ExposureBundle item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
