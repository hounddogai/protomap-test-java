package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling submission reservation. */
public record RollingSubmissionReservationValidator(List<RollingSubmissionReservationRule> rules) {
    public List<String> validate(RollingSubmissionReservation item) {
        List<String> problems = new ArrayList<>();
        for (RollingSubmissionReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingSubmissionReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingSubmissionReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingSubmissionReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
