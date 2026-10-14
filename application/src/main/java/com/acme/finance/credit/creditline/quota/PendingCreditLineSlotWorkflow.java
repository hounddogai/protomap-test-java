package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending credit line slots through their life cycle and keeps a journal of what it did. */
public record PendingCreditLineSlotWorkflow(
        PendingCreditLineSlotStore store,
        PendingCreditLineSlotValidator validator,
        Clock clock,
        List<String> journal,
        PendingCreditLineSlotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingCreditLineSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending credit line slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingCreditLineSlotStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        PendingCreditLineSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending credit line slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingCreditLineSlotStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        PendingCreditLineSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending credit line slot %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingCreditLineSlot item : store.list()) {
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
