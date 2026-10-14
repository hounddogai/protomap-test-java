package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultEliminationVarianceAllowedSegmentRule(
        List<String> allowed) implements DefaultEliminationVarianceRule {
    @Override
    public List<String> check(DefaultEliminationVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is above maximum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
