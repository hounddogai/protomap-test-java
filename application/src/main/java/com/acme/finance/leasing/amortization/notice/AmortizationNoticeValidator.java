package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization notice. */
public record AmortizationNoticeValidator(List<AmortizationNoticeRule> rules) {
    public List<String> validate(AmortizationNotice item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
