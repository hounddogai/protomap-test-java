package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves accrual preferences through their life cycle and keeps a journal of what it did. */
public record AccrualPreferenceManager(
        AccrualPreferenceStore store,
        AccrualPreferenceValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AccrualPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AccrualPreferenceStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        AccrualPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AccrualPreferenceStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AccrualPreference item : store.list()) {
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
