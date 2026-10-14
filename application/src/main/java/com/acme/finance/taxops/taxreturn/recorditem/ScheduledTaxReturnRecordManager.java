package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled tax return records through their life cycle and keeps a journal of what it did. */
public record ScheduledTaxReturnRecordManager(
        ScheduledTaxReturnRecordStore store,
        ScheduledTaxReturnRecordValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledTaxReturnRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ScheduledTaxReturnRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledTaxReturnRecordStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        ScheduledTaxReturnRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledTaxReturnRecordStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        ScheduledTaxReturnRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return record %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledTaxReturnRecord item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
