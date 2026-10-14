package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public record DeferralSlotRequiredSegmentRule(String message) implements DeferralSlotRule {
    @Override
    public List<String> check(DeferralSlot item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
