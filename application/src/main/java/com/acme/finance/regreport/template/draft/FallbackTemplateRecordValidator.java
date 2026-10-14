package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback template record. */
public record FallbackTemplateRecordValidator(List<FallbackTemplateRecordRule> rules) {
    public List<String> validate(FallbackTemplateRecord item) {
        List<String> problems = new ArrayList<>();
        for (FallbackTemplateRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackTemplateRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackTemplateRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackTemplateRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
