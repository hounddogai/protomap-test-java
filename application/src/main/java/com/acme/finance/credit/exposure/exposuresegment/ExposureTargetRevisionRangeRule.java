package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record ExposureTargetRevisionRangeRule(int min, int max) implements ExposureTargetRule {
    @Override
    public List<String> check(ExposureTarget item) {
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
