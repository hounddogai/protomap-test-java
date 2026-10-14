package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureTargetRequiredCodeRule(String message) implements PendingExposureTargetRule {
    @Override
    public List<String> check(PendingExposureTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
