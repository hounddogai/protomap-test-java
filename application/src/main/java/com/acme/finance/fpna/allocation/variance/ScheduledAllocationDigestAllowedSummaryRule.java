package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationDigestAllowedSummaryRule(
        List<String> allowed) implements ScheduledAllocationDigestRule {
    @Override
    public List<String> check(ScheduledAllocationDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is unknown", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
