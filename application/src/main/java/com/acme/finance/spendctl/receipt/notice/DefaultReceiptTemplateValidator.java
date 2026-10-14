package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default receipt template. */
public record DefaultReceiptTemplateValidator(List<DefaultReceiptTemplateRule> rules) {
    public List<String> validate(DefaultReceiptTemplate item) {
        List<String> problems = new ArrayList<>();
        for (DefaultReceiptTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultReceiptTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultReceiptTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultReceiptTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
