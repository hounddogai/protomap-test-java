package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scenario metrics through their life cycle and keeps a journal of what it did. */
public record ScenarioMetricDesk(
        ScenarioMetricStore store,
        ScenarioMetricValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScenarioMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScenarioMetricStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        ScenarioMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScenarioMetricStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ScenarioMetric item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            List<String> problems = validator.validate(item);
            if (problems.isEmpty()) {
                continue;
            }
            note(String.format("%s needs attention: %s", item.getCode(), String.join(", ", problems)));
            changed++;
        }
        return changed;
    }
}
