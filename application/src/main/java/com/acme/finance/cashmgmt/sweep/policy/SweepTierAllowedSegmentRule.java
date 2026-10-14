package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepTierAllowedSegmentRule(List<String> allowed) implements SweepTierRule {
    @Override
    public List<String> check(SweepTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is out of range", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
