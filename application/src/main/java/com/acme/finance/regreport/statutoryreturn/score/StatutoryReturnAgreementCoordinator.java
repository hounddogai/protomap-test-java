package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return agreements through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnAgreementCoordinator(
        StatutoryReturnAgreementStore store,
        StatutoryReturnAgreementValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        StatutoryReturnAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnAgreementStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        StatutoryReturnAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnAgreementStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StatutoryReturnAgreement item : store.list()) {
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
