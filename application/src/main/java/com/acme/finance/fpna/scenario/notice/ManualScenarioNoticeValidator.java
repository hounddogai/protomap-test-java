package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual scenario notice. */
public record ManualScenarioNoticeValidator(List<ManualScenarioNoticeRule> rules) {
    public List<String> validate(ManualScenarioNotice item) {
        List<String> problems = new ArrayList<>();
        for (ManualScenarioNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualScenarioNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualScenarioNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualScenarioNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
