package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default capital call slots through their life cycle and keeps a journal of what it did. */
public record DefaultCapitalCallSlotWorkflow(
        DefaultCapitalCallSlotStore store,
        DefaultCapitalCallSlotValidatorExtra validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultCapitalCallSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default capital call slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultCapitalCallSlotStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        DefaultCapitalCallSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default capital call slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultCapitalCallSlotStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (DefaultCapitalCallSlot item : store.list()) {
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
