package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureSnapshotRequiredFiscalPeriodRule(
        String message) implements ScheduledExposureSnapshotRule {
    @Override
    public List<String> check(ScheduledExposureSnapshot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
