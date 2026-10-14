package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template policy. */
public record TemplatePolicyValidator(List<TemplatePolicyRule> rules) {
    public List<String> validate(TemplatePolicy item) {
        List<String> problems = new ArrayList<>();
        for (TemplatePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplatePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplatePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplatePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
