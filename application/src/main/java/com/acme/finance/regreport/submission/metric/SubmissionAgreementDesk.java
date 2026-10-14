package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission agreements through their life cycle and keeps a journal of what it did. */
public record SubmissionAgreementDesk(
        SubmissionAgreementStore store,
        SubmissionAgreementValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SubmissionAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionAgreementStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        SubmissionAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionAgreementStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (SubmissionAgreement item : store.list()) {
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
