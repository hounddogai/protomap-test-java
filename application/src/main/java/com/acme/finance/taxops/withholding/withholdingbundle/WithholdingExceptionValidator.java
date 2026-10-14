package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding exception. */
public record WithholdingExceptionValidator(List<WithholdingExceptionRule> rules) {
    public List<String> validate(WithholdingException item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
