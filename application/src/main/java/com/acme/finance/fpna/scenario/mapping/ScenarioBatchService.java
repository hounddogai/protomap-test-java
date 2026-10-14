package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scenario batches through their life cycle and keeps a journal of what it did. */
public record ScenarioBatchService(
        ScenarioBatchStore store,
        ScenarioBatchValidator validator,
        Clock clock,
        List<String> journal,
        ScenarioBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ScenarioBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScenarioBatchStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        ScenarioBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScenarioBatchStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        ScenarioBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scenario batch %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScenarioBatch item : store.list()) {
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
