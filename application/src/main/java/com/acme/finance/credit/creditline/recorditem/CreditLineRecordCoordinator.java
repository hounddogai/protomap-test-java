package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line records through their life cycle and keeps a journal of what it did. */
public record CreditLineRecordCoordinator(
        CreditLineRecordStore store,
        CreditLineRecordValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CreditLineRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineRecordStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        CreditLineRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineRecordStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        CreditLineRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line record %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CreditLineRecord item : store.list()) {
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
