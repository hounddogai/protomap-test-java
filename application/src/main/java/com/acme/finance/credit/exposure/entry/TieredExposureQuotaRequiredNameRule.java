package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureQuotaRequiredNameRule(String message) implements TieredExposureQuotaRule {
    @Override
    public List<String> check(TieredExposureQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
