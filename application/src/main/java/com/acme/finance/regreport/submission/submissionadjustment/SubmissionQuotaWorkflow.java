package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission quotas through their life cycle and keeps a journal of what it did. */
public record SubmissionQuotaWorkflow(
        SubmissionQuotaStore store,
        SubmissionQuotaValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        SubmissionQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionQuotaStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        SubmissionQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionQuotaStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (SubmissionQuota item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
