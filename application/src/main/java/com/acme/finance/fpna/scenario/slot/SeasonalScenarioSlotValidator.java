package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal scenario slot. */
public record SeasonalScenarioSlotValidator(List<SeasonalScenarioSlotRule> rules) {
    public List<String> validate(SeasonalScenarioSlot item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalScenarioSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalScenarioSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalScenarioSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalScenarioSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
