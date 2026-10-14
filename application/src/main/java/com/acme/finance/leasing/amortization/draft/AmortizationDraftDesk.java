package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves amortization drafts through their life cycle and keeps a journal of what it did. */
public record AmortizationDraftDesk(
        AmortizationDraftStore store,
        AmortizationDraftValidator validator,
        Clock clock,
        List<String> journal,
        AmortizationDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AmortizationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AmortizationDraftStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        AmortizationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AmortizationDraftStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        AmortizationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization draft %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AmortizationDraft item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
