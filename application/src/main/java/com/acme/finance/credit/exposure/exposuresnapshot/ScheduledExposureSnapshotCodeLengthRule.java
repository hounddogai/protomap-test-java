package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureSnapshotCodeLengthRule(int maxLength) implements ScheduledExposureSnapshotRule {
    @Override
    public List<String> check(ScheduledExposureSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
