package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves allocation drafts through their life cycle and keeps a journal of what it did. */
public record AllocationDraftDesk(
        AllocationDraftStore store,
        AllocationDraftValidator validator,
        Clock clock,
        List<String> journal,
        AllocationDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AllocationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AllocationDraftStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        AllocationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AllocationDraftStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        AllocationDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation draft %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AllocationDraft item : store.list()) {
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
