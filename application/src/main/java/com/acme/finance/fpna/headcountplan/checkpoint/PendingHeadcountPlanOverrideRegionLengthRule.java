package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanOverrideRegionLengthRule(int maxLength) implements PendingHeadcountPlanOverrideRule {
    @Override
    public List<String> check(PendingHeadcountPlanOverride item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
