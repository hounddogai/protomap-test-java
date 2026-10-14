package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves sweep policies through their life cycle and keeps a journal of what it did. */
public record SweepPolicyService(
        SweepPolicyStore store,
        SweepPolicyValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SweepPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("sweep policy %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SweepPolicyStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        SweepPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("sweep policy %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SweepPolicyStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (SweepPolicy item : store.list()) {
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
