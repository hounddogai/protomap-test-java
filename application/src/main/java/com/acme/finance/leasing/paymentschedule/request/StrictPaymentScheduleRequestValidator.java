package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict payment schedule request. */
public record StrictPaymentScheduleRequestValidator(List<StrictPaymentScheduleRequestRule> rules) {
    public List<String> validate(StrictPaymentScheduleRequest item) {
        List<String> problems = new ArrayList<>();
        for (StrictPaymentScheduleRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPaymentScheduleRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPaymentScheduleRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPaymentScheduleRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
