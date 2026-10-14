package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive right of use quota. */
public record AdaptiveRightOfUseQuotaValidator(List<AdaptiveRightOfUseQuotaRule> rules) {
    public List<String> validate(AdaptiveRightOfUseQuota item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveRightOfUseQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveRightOfUseQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveRightOfUseQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveRightOfUseQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
