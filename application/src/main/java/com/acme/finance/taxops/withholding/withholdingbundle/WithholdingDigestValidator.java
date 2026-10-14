package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding digest. */
public record WithholdingDigestValidator(List<WithholdingDigestRule> rules) {
    public List<String> validate(WithholdingDigest item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
