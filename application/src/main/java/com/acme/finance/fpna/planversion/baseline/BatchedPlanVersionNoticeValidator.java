package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched plan version notice. */
public record BatchedPlanVersionNoticeValidator(List<BatchedPlanVersionNoticeRule> rules) {
    public List<String> validate(BatchedPlanVersionNotice item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPlanVersionNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPlanVersionNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPlanVersionNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPlanVersionNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
