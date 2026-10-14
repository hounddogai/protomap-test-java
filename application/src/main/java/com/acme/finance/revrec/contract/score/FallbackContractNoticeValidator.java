package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback contract notice. */
public record FallbackContractNoticeValidator(List<FallbackContractNoticeRule> rules) {
    public List<String> validate(FallbackContractNotice item) {
        List<String> problems = new ArrayList<>();
        for (FallbackContractNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackContractNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackContractNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackContractNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
