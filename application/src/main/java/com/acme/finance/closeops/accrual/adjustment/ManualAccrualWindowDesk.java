package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual accrual windows through their life cycle and keeps a journal of what it did. */
public record ManualAccrualWindowDesk(
        ManualAccrualWindowStore store,
        ManualAccrualWindowValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ManualAccrualWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual accrual window %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualAccrualWindowStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        ManualAccrualWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual accrual window %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualAccrualWindowStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualAccrualWindow item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
