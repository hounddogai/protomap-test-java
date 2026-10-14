package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan template. */
public record HeadcountPlanTemplateValidator(List<HeadcountPlanTemplateRule> rules) {
    public List<String> validate(HeadcountPlanTemplate item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
