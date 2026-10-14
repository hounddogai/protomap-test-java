package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease request. */
public record LeaseRequestValidator(List<LeaseRequestRule> rules) {
    public List<String> validate(LeaseRequest item) {
        List<String> problems = new ArrayList<>();
        for (LeaseRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
