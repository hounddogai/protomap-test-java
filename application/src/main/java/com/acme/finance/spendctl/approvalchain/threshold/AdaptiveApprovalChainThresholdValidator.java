package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive approval chain threshold. */
public record AdaptiveApprovalChainThresholdValidator(List<AdaptiveApprovalChainThresholdRule> rules) {
    public List<String> validate(AdaptiveApprovalChainThreshold item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveApprovalChainThresholdRule rule : rules) {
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

    public void requireValid(AdaptiveApprovalChainThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveApprovalChainThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveApprovalChainThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
