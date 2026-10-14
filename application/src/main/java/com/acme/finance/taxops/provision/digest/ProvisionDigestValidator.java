package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision digest. */
public record ProvisionDigestValidator(List<ProvisionDigestRule> rules) {
    public List<String> validate(ProvisionDigest item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
