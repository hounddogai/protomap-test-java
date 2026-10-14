package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSnapshotLimitRangeRule(int min, int max) implements ProvisionSnapshotRule {
    @Override
    public List<String> check(ProvisionSnapshot item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
