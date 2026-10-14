package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending headcount plan overrides through their life cycle and keeps a journal of what it did. */
public record PendingHeadcountPlanOverrideDesk(
        PendingHeadcountPlanOverrideStore store,
        PendingHeadcountPlanOverrideValidator validator,
        Clock clock,
        List<String> journal,
        PendingHeadcountPlanOverrideEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingHeadcountPlanOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending headcount plan override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingHeadcountPlanOverrideStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        PendingHeadcountPlanOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending headcount plan override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingHeadcountPlanOverrideStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        PendingHeadcountPlanOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending headcount plan override %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingHeadcountPlanOverride item : store.list()) {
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
