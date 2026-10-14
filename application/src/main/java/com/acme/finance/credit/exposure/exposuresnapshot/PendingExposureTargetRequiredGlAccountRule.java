package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureTargetRequiredGlAccountRule(String message) implements PendingExposureTargetRule {
    @Override
    public List<String> check(PendingExposureTarget item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
