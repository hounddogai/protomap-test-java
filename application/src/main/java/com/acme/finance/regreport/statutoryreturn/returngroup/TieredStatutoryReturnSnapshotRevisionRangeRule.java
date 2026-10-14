package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnSnapshotRevisionRangeRule(
        int min,
        int max) implements TieredStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(TieredStatutoryReturnSnapshot item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
