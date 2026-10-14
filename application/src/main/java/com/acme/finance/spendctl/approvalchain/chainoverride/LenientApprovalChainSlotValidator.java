package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient approval chain slot. */
public record LenientApprovalChainSlotValidator(List<LenientApprovalChainSlotRule> rules) {
    public List<String> validate(LenientApprovalChainSlot item) {
        List<String> problems = new ArrayList<>();
        for (LenientApprovalChainSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientApprovalChainSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientApprovalChainSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientApprovalChainSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
