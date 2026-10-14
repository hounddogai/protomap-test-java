package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientRenewalVarianceRequiredRegionRule(String message) implements LenientRenewalVarianceRule {
    @Override
    public List<String> check(LenientRenewalVariance item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
