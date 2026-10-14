package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary standalone price request. */
public record PrimaryStandalonePriceRequestValidator(List<PrimaryStandalonePriceRequestRule> rules) {
    public List<String> validate(PrimaryStandalonePriceRequest item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryStandalonePriceRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryStandalonePriceRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryStandalonePriceRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryStandalonePriceRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
