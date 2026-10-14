package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseDraftFxRateRangeRule(double min, double max) implements LegacyRightOfUseDraftRule {
    @Override
    public List<String> check(LegacyRightOfUseDraft item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
