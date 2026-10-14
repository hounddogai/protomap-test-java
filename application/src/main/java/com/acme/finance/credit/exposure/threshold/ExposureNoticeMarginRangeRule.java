package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public record ExposureNoticeMarginRangeRule(double min, double max) implements ExposureNoticeRule {
    @Override
    public List<String> check(ExposureNotice item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
