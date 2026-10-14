package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingAccrualManifestExposureRangeRule(double min, double max) implements PendingAccrualManifestRule {
    @Override
    public List<String> check(PendingAccrualManifest item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
