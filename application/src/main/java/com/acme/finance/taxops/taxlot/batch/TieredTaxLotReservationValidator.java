package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered tax lot reservation. */
public record TieredTaxLotReservationValidator(List<TieredTaxLotReservationRule> rules) {
    public List<String> validate(TieredTaxLotReservation item) {
        List<String> problems = new ArrayList<>();
        for (TieredTaxLotReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredTaxLotReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredTaxLotReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredTaxLotReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
