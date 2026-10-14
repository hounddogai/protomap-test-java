package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain mapping. */
public record ApprovalChainMappingValidator(List<ApprovalChainMappingRule> rules) {
    public List<String> validate(ApprovalChainMapping item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
