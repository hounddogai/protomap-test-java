package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal capital call request. */
public record SeasonalCapitalCallRequestValidator(List<SeasonalCapitalCallRequestRule> rules) {
    public List<String> validate(SeasonalCapitalCallRequest item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCapitalCallRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCapitalCallRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCapitalCallRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCapitalCallRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
