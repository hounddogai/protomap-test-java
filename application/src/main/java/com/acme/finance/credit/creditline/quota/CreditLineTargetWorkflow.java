package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line targets through their life cycle and keeps a journal of what it did. */
public record CreditLineTargetWorkflow(
        CreditLineTargetStore store,
        CreditLineTargetValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CreditLineTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineTargetStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        CreditLineTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineTargetStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        CreditLineTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line target %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (CreditLineTarget item : store.list()) {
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
