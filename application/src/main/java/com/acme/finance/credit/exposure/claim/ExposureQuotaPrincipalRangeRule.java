package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public record ExposureQuotaPrincipalRangeRule(double min, double max) implements ExposureQuotaRule {
    @Override
    public List<String> check(ExposureQuota item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
