package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseManifestValueDateRangeRule(int min, int max) implements GlobalLeaseManifestRule {
    @Override
    public List<String> check(GlobalLeaseManifest item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
