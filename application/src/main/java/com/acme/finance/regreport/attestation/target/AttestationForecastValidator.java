package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation forecast. */
public record AttestationForecastValidator(List<AttestationForecastRule> rules) {
    public List<String> validate(AttestationForecast item) {
        List<String> problems = new ArrayList<>();
        for (AttestationForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
