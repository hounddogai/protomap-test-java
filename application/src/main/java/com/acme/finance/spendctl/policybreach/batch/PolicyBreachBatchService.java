package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach batches through their life cycle and keeps a journal of what it did. */
public record PolicyBreachBatchService(
        PolicyBreachBatchStore store,
        PolicyBreachBatchValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PolicyBreachBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachBatchStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        PolicyBreachBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachBatchStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        PolicyBreachBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach batch %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PolicyBreachBatch item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
