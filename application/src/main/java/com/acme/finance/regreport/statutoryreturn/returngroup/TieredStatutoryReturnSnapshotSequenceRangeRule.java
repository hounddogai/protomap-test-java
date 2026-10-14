package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnSnapshotSequenceRangeRule(
        int min,
        int max) implements TieredStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(TieredStatutoryReturnSnapshot item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
