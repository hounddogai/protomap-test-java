package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseQuotaFxRateRangeRule(double min, double max) implements PrimaryRightOfUseQuotaRule {
    @Override
    public List<String> check(PrimaryRightOfUseQuota item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
