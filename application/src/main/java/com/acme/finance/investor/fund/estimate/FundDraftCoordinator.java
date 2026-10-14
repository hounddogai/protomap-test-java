package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fund drafts through their life cycle and keeps a journal of what it did. */
public record FundDraftCoordinator(
        FundDraftStore store,
        FundDraftValidator validator,
        Clock clock,
        List<String> journal,
        FundDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FundDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FundDraftStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        FundDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FundDraftStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        FundDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fund draft %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FundDraft item : store.list()) {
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
