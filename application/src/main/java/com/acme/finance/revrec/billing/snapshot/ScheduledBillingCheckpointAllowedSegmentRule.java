package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledBillingCheckpointAllowedSegmentRule(
        List<String> allowed) implements ScheduledBillingCheckpointRule {
    @Override
    public List<String> check(ScheduledBillingCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is too long", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
