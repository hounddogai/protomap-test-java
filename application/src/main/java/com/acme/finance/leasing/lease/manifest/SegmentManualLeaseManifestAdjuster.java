package com.acme.finance.leasing.lease.manifest;

import java.util.Map;

public record SegmentManualLeaseManifestAdjuster(Map<String, Double> factors) implements ManualLeaseManifestFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ManualLeaseManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
