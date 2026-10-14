package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledStatutoryReturnRecordStartsAtRangeRule(
        int min,
        int max) implements ScheduledStatutoryReturnRecordRule {
    @Override
    public List<String> check(ScheduledStatutoryReturnRecord item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
