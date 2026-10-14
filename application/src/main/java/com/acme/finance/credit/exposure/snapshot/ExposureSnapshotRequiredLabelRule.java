package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ExposureSnapshotRequiredLabelRule(String message) implements ExposureSnapshotRule {
    @Override
    public List<String> check(ExposureSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
