package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual billing notice. */
public record ManualBillingNoticeValidator(List<ManualBillingNoticeRule> rules) {
    public List<String> validate(ManualBillingNotice item) {
        List<String> problems = new ArrayList<>();
        for (ManualBillingNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualBillingNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualBillingNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualBillingNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
