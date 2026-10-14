package com.acme.finance.taxops.withholding.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched withholding manifest. */
public record BatchedWithholdingManifestValidator(List<BatchedWithholdingManifestRule> rules) {
    public List<String> validate(BatchedWithholdingManifest item) {
        List<String> problems = new ArrayList<>();
        for (BatchedWithholdingManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedWithholdingManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedWithholdingManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedWithholdingManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
