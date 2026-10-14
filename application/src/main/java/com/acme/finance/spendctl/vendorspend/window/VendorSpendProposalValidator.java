package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend proposal. */
public record VendorSpendProposalValidator(List<VendorSpendProposalRule> rules) {
    public List<String> validate(VendorSpendProposal item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
