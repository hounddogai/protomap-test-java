package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered approval chain draft. */
public record TieredApprovalChainDraftValidator(List<TieredApprovalChainDraftRule> rules) {
    public List<String> validate(TieredApprovalChainDraft item) {
        List<String> problems = new ArrayList<>();
        for (TieredApprovalChainDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredApprovalChainDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredApprovalChainDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredApprovalChainDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
