package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient receipt variance. */
public record LenientReceiptVarianceValidator(List<LenientReceiptVarianceRule> rules) {
    public List<String> validate(LenientReceiptVariance item) {
        List<String> problems = new ArrayList<>();
        for (LenientReceiptVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientReceiptVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientReceiptVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientReceiptVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
