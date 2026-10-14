package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain record. */
public record ApprovalChainRecordValidator(List<ApprovalChainRecordRule> rules) {
    public List<String> validate(ApprovalChainRecord item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
