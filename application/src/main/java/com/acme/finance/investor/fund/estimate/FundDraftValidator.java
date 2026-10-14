package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fund draft. */
public record FundDraftValidator(List<FundDraftRule> rules) {
    public List<String> validate(FundDraft item) {
        List<String> problems = new ArrayList<>();
        for (FundDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FundDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FundDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FundDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
