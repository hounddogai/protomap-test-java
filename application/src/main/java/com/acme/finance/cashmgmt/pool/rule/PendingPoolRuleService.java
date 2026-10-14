package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending pool rules through their life cycle and keeps a journal of what it did. */
public record PendingPoolRuleService(
        PendingPoolRuleStore store,
        PendingPoolRuleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingPoolRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending pool rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingPoolRuleStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        PendingPoolRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending pool rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingPoolRuleStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingPoolRule item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
