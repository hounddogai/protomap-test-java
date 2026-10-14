package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback withholding digest. */
public record FallbackWithholdingDigestValidator(List<FallbackWithholdingDigestRule> rules) {
    public List<String> validate(FallbackWithholdingDigest item) {
        List<String> problems = new ArrayList<>();
        for (FallbackWithholdingDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackWithholdingDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackWithholdingDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackWithholdingDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
