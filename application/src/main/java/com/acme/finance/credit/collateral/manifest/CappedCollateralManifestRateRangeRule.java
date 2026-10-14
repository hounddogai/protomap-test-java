package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedCollateralManifestRateRangeRule(double min, double max) implements CappedCollateralManifestRule {
    @Override
    public List<String> check(CappedCollateralManifest item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
