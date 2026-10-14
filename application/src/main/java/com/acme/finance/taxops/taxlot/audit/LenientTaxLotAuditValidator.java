package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient tax lot audit. */
public record LenientTaxLotAuditValidator(List<LenientTaxLotAuditRule> rules) {
    public List<String> validate(LenientTaxLotAudit item) {
        List<String> problems = new ArrayList<>();
        for (LenientTaxLotAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientTaxLotAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientTaxLotAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientTaxLotAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
