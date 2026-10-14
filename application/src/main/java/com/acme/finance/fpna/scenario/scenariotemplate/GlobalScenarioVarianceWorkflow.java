package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global scenario variances through their life cycle and keeps a journal of what it did. */
public record GlobalScenarioVarianceWorkflow(
        GlobalScenarioVarianceStore store,
        GlobalScenarioVarianceValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        GlobalScenarioVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global scenario variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalScenarioVarianceStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        GlobalScenarioVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global scenario variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalScenarioVarianceStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (GlobalScenarioVariance item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
