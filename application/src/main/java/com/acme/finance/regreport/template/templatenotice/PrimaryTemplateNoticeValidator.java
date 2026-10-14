package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary template notice. */
public record PrimaryTemplateNoticeValidator(List<PrimaryTemplateNoticeRule> rules) {
    public List<String> validate(PrimaryTemplateNotice item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryTemplateNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryTemplateNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryTemplateNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryTemplateNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
