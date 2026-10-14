package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientContractSegmentPinnedGuardRule(double limit) implements LenientContractSegmentRule {
    @Override
    public List<String> check(LenientContractSegment item) {
        if (item.isPinned() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while pinned", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
