package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseEstimateAllowedCodeRule(List<String> allowed) implements ScheduledLeaseEstimateRule {
    @Override
    public List<String> check(ScheduledLeaseEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
