package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAssignmentAllowedSegmentRule(
        List<String> allowed) implements StandalonePriceAssignmentRule {
    @Override
    public List<String> check(StandalonePriceAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is below minimum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
