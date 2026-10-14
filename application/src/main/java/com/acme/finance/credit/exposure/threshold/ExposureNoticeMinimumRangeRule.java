package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public record ExposureNoticeMinimumRangeRule(double min, double max) implements ExposureNoticeRule {
    @Override
    public List<String> check(ExposureNotice item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
