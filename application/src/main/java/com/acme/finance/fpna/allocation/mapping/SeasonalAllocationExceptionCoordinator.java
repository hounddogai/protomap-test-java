package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal allocation exceptions through their life cycle and keeps a journal of what it did. */
public record SeasonalAllocationExceptionCoordinator(
        SeasonalAllocationExceptionStore store,
        SeasonalAllocationExceptionValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SeasonalAllocationException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal allocation exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalAllocationExceptionStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        SeasonalAllocationException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal allocation exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalAllocationExceptionStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (SeasonalAllocationException item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
