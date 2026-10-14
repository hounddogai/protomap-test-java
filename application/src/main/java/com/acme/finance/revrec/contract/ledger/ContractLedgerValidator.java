package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract ledger. */
public record ContractLedgerValidator(List<ContractLedgerRule> rules) {
    public List<String> validate(ContractLedger item) {
        List<String> problems = new ArrayList<>();
        for (ContractLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
