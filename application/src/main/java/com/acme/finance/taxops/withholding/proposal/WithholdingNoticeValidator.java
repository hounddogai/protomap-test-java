package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding notice. */
public record WithholdingNoticeValidator(List<WithholdingNoticeRule> rules) {
    public List<String> validate(WithholdingNotice item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
