package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRecordRetriesRangeRule(int min, int max) implements ProvisionRecordRule {
    @Override
    public List<String> check(ProvisionRecord item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
