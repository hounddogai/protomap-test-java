package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient right of use tiers through their life cycle and keeps a journal of what it did. */
public record LenientRightOfUseTierCoordinator(
        LenientRightOfUseTierStore store,
        LenientRightOfUseTierValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        LenientRightOfUseTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient right of use tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientRightOfUseTierStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        LenientRightOfUseTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient right of use tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientRightOfUseTierStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LenientRightOfUseTier item : store.list()) {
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
