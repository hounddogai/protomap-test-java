package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach records through their life cycle and keeps a journal of what it did. */
public record PolicyBreachRecordManager(
        PolicyBreachRecordStore store,
        PolicyBreachRecordValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachRecordStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        PolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachRecordStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        PolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach record %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PolicyBreachRecord item : store.list()) {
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
