package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision notice. */
public record ProvisionNoticeValidator(List<ProvisionNoticeRule> rules) {
    public List<String> validate(ProvisionNotice item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
