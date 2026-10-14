package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver proposal. */
public record DriverProposalValidator(List<DriverProposalRule> rules) {
    public List<String> validate(DriverProposal item) {
        List<String> problems = new ArrayList<>();
        for (DriverProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
