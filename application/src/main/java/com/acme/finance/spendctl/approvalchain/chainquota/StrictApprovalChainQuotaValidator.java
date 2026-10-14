package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict approval chain quota. */
public record StrictApprovalChainQuotaValidator(List<StrictApprovalChainQuotaRule> rules) {
    public List<String> validate(StrictApprovalChainQuota item) {
        List<String> problems = new ArrayList<>();
        for (StrictApprovalChainQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictApprovalChainQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictApprovalChainQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictApprovalChainQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
