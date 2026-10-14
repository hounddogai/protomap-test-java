package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalExposureSnapshotRequiredCodeRule(String message) implements RegionalExposureSnapshotRule {
    @Override
    public List<String> check(RegionalExposureSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
