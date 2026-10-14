package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered tax return policy. */
public record TieredTaxReturnPolicyValidator(List<TieredTaxReturnPolicyRule> rules) {
    public List<String> validate(TieredTaxReturnPolicy item) {
        List<String> problems = new ArrayList<>();
        for (TieredTaxReturnPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredTaxReturnPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredTaxReturnPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredTaxReturnPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
