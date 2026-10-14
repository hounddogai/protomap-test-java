package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSnapshotRequiredLocaleRule(String message) implements HeadcountPlanSnapshotRule {
    @Override
    public List<String> check(HeadcountPlanSnapshot item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
