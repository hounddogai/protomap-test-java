package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending performance obligation agreements through their life cycle and keeps a journal of what it did. */
public record PendingPerformanceObligationAgreementService(
        PendingPerformanceObligationAgreementStore store,
        PendingPerformanceObligationAgreementValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PendingPerformanceObligationAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending performance obligation agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingPerformanceObligationAgreementStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void complete(String code, String reason) {
        PendingPerformanceObligationAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending performance obligation agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingPerformanceObligationAgreementStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PendingPerformanceObligationAgreement item : store.list()) {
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
