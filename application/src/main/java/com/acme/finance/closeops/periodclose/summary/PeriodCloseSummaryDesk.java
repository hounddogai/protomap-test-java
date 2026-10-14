package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close summaries through their life cycle and keeps a journal of what it did. */
public record PeriodCloseSummaryDesk(
        PeriodCloseSummaryStore store,
        PeriodCloseSummaryValidator validator,
        Clock clock,
        List<String> journal,
        PeriodCloseSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PeriodCloseSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseSummaryStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        PeriodCloseSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseSummaryStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        PeriodCloseSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close summary %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PeriodCloseSummary item : store.list()) {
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
