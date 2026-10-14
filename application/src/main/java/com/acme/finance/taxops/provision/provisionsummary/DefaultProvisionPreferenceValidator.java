package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default provision preference. */
public record DefaultProvisionPreferenceValidator(List<DefaultProvisionPreferenceRule> rules) {
    public List<String> validate(DefaultProvisionPreference item) {
        List<String> problems = new ArrayList<>();
        for (DefaultProvisionPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultProvisionPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultProvisionPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultProvisionPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
