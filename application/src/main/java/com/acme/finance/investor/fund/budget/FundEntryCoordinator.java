package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fund entries through their life cycle and keeps a journal of what it did. */
public record FundEntryCoordinator(
        FundEntryStore store,
        FundEntryValidator validator,
        Clock clock,
        List<String> journal,
        FundEntryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FundEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund entry %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FundEntryStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        FundEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund entry %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FundEntryStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        FundEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund entry %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FundEntry item : store.list()) {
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
