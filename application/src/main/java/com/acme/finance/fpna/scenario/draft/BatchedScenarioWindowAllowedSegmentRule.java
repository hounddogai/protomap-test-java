package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedScenarioWindowAllowedSegmentRule(List<String> allowed) implements BatchedScenarioWindowRule {
    @Override
    public List<String> check(BatchedScenarioWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is inconsistent", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
