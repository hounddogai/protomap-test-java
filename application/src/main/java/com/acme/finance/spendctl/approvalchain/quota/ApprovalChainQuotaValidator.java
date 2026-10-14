package com.acme.finance.spendctl.approvalchain.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain quota. */
public record ApprovalChainQuotaValidator(List<ApprovalChainQuotaRule> rules) {
    public List<String> validate(ApprovalChainQuota item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
