package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy accrual notices through their life cycle and keeps a journal of what it did. */
public record LegacyAccrualNoticeCoordinator(
        LegacyAccrualNoticeStore store,
        LegacyAccrualNoticeValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyAccrualNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy accrual notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAccrualNoticeStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        LegacyAccrualNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy accrual notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAccrualNoticeStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyAccrualNotice item : store.list()) {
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
