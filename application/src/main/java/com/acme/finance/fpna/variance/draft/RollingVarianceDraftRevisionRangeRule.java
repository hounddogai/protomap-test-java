package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingVarianceDraftRevisionRangeRule(int min, int max) implements RollingVarianceDraftRule {
    @Override
    public List<String> check(RollingVarianceDraft item) {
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
