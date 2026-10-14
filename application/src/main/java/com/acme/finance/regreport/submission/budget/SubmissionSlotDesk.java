package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission slots through their life cycle and keeps a journal of what it did. */
public record SubmissionSlotDesk(
        SubmissionSlotStore store,
        SubmissionSlotValidator validator,
        Clock clock,
        List<String> journal,
        SubmissionSlotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SubmissionSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionSlotStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        SubmissionSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionSlotStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        SubmissionSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission slot %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (SubmissionSlot item : store.list()) {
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
