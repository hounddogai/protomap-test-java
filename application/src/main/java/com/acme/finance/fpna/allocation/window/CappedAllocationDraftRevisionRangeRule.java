package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationDraftRevisionRangeRule(int min, int max) implements CappedAllocationDraftRule {
    @Override
    public List<String> check(CappedAllocationDraft item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
