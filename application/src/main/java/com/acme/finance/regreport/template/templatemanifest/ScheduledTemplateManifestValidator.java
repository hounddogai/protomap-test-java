package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled template manifest. */
public record ScheduledTemplateManifestValidator(List<ScheduledTemplateManifestRule> rules) {
    public List<String> validate(ScheduledTemplateManifest item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTemplateManifestRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(ScheduledTemplateManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTemplateManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTemplateManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
