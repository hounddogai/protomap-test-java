package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientCollateralDigestPrincipalRangeRule(double min, double max) implements LenientCollateralDigestRule {
    @Override
    public List<String> check(LenientCollateralDigest item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
