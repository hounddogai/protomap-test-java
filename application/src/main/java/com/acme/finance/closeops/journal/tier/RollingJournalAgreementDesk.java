package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling journal agreements through their life cycle and keeps a journal of what it did. */
public record RollingJournalAgreementDesk(
        RollingJournalAgreementStore store,
        RollingJournalAgreementValidator validator,
        Clock clock,
        List<String> journal,
        RollingJournalAgreementEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingJournalAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling journal agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingJournalAgreementStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        RollingJournalAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling journal agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingJournalAgreementStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        RollingJournalAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling journal agreement %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RollingJournalAgreement item : store.list()) {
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
