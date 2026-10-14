package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralRecordRateRangeRule(double min, double max) implements DeferralRecordRule {
    @Override
    public List<String> check(DeferralRecord item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
