package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves right of use policies through their life cycle and keeps a journal of what it did. */
public record RightOfUsePolicyWorkflow(
        RightOfUsePolicyStore store,
        RightOfUsePolicyValidator validator,
        Clock clock,
        List<String> journal,
        RightOfUsePolicyEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RightOfUsePolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use policy %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RightOfUsePolicyStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        RightOfUsePolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use policy %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RightOfUsePolicyStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        RightOfUsePolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use policy %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RightOfUsePolicy item : store.list()) {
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
