package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback withholding slots through their life cycle and keeps a journal of what it did. */
public record FallbackWithholdingSlotWorkflow(
        FallbackWithholdingSlotStore store,
        FallbackWithholdingSlotValidator validator,
        Clock clock,
        List<String> journal,
        FallbackWithholdingSlotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackWithholdingSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackWithholdingSlotStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        FallbackWithholdingSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackWithholdingSlotStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        FallbackWithholdingSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding slot %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FallbackWithholdingSlot item : store.list()) {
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
