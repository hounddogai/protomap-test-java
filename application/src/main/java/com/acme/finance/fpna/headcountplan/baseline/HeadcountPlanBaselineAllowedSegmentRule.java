package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBaselineAllowedSegmentRule(List<String> allowed) implements HeadcountPlanBaselineRule {
    @Override
    public List<String> check(HeadcountPlanBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is not allowed", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
