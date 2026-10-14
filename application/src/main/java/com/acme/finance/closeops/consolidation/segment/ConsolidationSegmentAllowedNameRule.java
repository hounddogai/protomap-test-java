package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationSegmentAllowedNameRule(List<String> allowed) implements ConsolidationSegmentRule {
    @Override
    public List<String> check(ConsolidationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
