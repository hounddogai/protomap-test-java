package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalExposureSnapshotRequiredLabelRule(String message) implements RegionalExposureSnapshotRule {
    @Override
    public List<String> check(RegionalExposureSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
