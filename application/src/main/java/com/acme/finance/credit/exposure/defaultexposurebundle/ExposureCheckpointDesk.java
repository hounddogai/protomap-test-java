package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves exposure checkpoints through their life cycle and keeps a journal of what it did. */
public record ExposureCheckpointDesk(
        ExposureCheckpointStore store,
        ExposureCheckpointValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ExposureCheckpoint item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure checkpoint %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ExposureCheckpointStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        ExposureCheckpoint item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure checkpoint %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ExposureCheckpointStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ExposureCheckpoint item : store.list()) {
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
