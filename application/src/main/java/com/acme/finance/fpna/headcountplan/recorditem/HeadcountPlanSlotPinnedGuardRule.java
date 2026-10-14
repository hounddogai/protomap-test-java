package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSlotPinnedGuardRule(double limit) implements HeadcountPlanSlotRule {
    @Override
    public List<String> check(HeadcountPlanSlot item) {
        if (item.isPinned() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(String.format("ratio %s exceeds %s while pinned", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
