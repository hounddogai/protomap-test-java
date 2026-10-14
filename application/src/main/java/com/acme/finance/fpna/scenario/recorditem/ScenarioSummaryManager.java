package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scenario summaries through their life cycle and keeps a journal of what it did. */
public record ScenarioSummaryManager(
        ScenarioSummaryStore store,
        ScenarioSummaryValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScenarioSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScenarioSummaryStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        ScenarioSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScenarioSummaryStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScenarioSummary item : store.list()) {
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
