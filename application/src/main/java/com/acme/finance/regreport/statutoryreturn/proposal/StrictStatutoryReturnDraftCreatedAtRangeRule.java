package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnDraftCreatedAtRangeRule(int min, int max) implements StrictStatutoryReturnDraftRule {
    @Override
    public List<String> check(StrictStatutoryReturnDraft item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
