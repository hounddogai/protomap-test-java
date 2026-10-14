package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionNoticeCostRangeRule(double min, double max) implements ProvisionNoticeRule {
    @Override
    public List<String> check(ProvisionNotice item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
