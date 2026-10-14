package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional limit breach agreements through their life cycle and keeps a journal of what it did. */
public record RegionalLimitBreachAgreementWorkflow(
        RegionalLimitBreachAgreementStore store,
        RegionalLimitBreachAgreementValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RegionalLimitBreachAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional limit breach agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalLimitBreachAgreementStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        RegionalLimitBreachAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional limit breach agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalLimitBreachAgreementStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RegionalLimitBreachAgreement item : store.list()) {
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
