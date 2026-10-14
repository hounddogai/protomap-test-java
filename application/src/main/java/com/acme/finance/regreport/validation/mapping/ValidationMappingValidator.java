package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation mapping. */
public record ValidationMappingValidator(List<ValidationMappingRule> rules) {
    public List<String> validate(ValidationMapping item) {
        List<String> problems = new ArrayList<>();
        for (ValidationMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
