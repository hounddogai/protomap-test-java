package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary deferral summaries through their life cycle and keeps a journal of what it did. */
public record PrimaryDeferralSummaryManager(
        PrimaryDeferralSummaryStore store,
        PrimaryDeferralSummaryValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryDeferralSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PrimaryDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary deferral summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryDeferralSummaryStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        PrimaryDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary deferral summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryDeferralSummaryStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        PrimaryDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary deferral summary %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PrimaryDeferralSummary item : store.list()) {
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
