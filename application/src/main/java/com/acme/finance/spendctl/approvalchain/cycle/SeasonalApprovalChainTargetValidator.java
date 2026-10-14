package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal approval chain target. */
public record SeasonalApprovalChainTargetValidator(List<SeasonalApprovalChainTargetRule> rules) {
    public List<String> validate(SeasonalApprovalChainTarget item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalApprovalChainTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalApprovalChainTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalApprovalChainTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalApprovalChainTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
