package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSlotTitleLengthRule(int maxLength) implements HeadcountPlanSlotRule {
    @Override
    public List<String> check(HeadcountPlanSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
