package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped scenario notice. */
public record CappedScenarioNoticeValidator(List<CappedScenarioNoticeRule> rules) {
    public List<String> validate(CappedScenarioNotice item) {
        List<String> problems = new ArrayList<>();
        for (CappedScenarioNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedScenarioNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedScenarioNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedScenarioNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
