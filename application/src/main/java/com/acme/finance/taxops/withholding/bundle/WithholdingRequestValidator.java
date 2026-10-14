package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding request. */
public record WithholdingRequestValidator(List<WithholdingRequestRule> rules) {
    public List<String> validate(WithholdingRequest item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
