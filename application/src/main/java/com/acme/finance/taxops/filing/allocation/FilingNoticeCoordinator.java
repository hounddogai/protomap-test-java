package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves filing notices through their life cycle and keeps a journal of what it did. */
public record FilingNoticeCoordinator(
        FilingNoticeStore store,
        FilingNoticeValidator validator,
        Clock clock,
        List<String> journal,
        FilingNoticeEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FilingNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FilingNoticeStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        FilingNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FilingNoticeStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        FilingNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing notice %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FilingNotice item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
