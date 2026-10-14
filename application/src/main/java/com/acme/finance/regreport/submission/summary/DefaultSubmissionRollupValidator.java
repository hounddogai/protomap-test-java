package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default submission rollup. */
public record DefaultSubmissionRollupValidator(List<DefaultSubmissionRollupRule> rules) {
    public List<String> validate(DefaultSubmissionRollup item) {
        List<String> problems = new ArrayList<>();
        for (DefaultSubmissionRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultSubmissionRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultSubmissionRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultSubmissionRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
