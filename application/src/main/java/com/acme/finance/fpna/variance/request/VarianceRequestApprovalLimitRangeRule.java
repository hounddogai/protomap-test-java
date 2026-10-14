package com.acme.finance.fpna.variance.request;

import java.util.ArrayList;
import java.util.List;

public record VarianceRequestApprovalLimitRangeRule(double min, double max) implements VarianceRequestRule {
    @Override
    public List<String> check(VarianceRequest item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
