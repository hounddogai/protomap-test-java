package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain exception. */
public record ApprovalChainExceptionValidator(List<ApprovalChainExceptionRule> rules) {
    public List<String> validate(ApprovalChainException item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainExceptionRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
