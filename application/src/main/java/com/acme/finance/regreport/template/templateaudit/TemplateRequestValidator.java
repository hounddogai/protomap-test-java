package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template request. */
public record TemplateRequestValidator(List<TemplateRequestRule> rules) {
    public List<String> validate(TemplateRequest item) {
        List<String> problems = new ArrayList<>();
        for (TemplateRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
