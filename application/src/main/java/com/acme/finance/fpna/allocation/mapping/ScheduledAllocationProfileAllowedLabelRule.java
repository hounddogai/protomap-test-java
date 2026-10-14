package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationProfileAllowedLabelRule(
        List<String> allowed) implements ScheduledAllocationProfileRule {
    @Override
    public List<String> check(ScheduledAllocationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
