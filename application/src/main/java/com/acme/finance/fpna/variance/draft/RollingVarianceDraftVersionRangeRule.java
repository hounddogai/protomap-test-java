package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingVarianceDraftVersionRangeRule(int min, int max) implements RollingVarianceDraftRule {
    @Override
    public List<String> check(RollingVarianceDraft item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
