package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationManifestAllowedSegmentRule(List<String> allowed) implements ConsolidationManifestRule {
    @Override
    public List<String> check(ConsolidationManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is stale", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
