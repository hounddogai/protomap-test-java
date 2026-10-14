package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves plan version bundles through their life cycle and keeps a journal of what it did. */
public record PlanVersionBundleDesk(
        PlanVersionBundleStore store,
        PlanVersionBundleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PlanVersionBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("plan version bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PlanVersionBundleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        PlanVersionBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("plan version bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PlanVersionBundleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PlanVersionBundle item : store.list()) {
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
