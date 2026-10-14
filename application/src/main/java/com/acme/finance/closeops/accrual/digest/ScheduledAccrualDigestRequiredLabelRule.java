package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAccrualDigestRequiredLabelRule(String message) implements ScheduledAccrualDigestRule {
    @Override
    public List<String> check(ScheduledAccrualDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
