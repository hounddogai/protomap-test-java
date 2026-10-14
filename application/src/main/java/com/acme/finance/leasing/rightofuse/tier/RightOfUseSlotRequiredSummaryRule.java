package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSlotRequiredSummaryRule(String message) implements RightOfUseSlotRule {
    @Override
    public List<String> check(RightOfUseSlot item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
