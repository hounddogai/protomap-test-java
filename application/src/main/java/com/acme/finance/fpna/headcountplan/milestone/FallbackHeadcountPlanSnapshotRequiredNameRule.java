package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSnapshotRequiredNameRule(
        String message) implements FallbackHeadcountPlanSnapshotRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
