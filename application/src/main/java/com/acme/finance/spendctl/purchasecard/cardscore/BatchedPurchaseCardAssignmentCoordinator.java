package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched purchase card assignments through their life cycle and keeps a journal of what it did. */
public record BatchedPurchaseCardAssignmentCoordinator(
        BatchedPurchaseCardAssignmentStore store,
        BatchedPurchaseCardAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        BatchedPurchaseCardAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedPurchaseCardAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched purchase card assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPurchaseCardAssignmentStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        BatchedPurchaseCardAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched purchase card assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPurchaseCardAssignmentStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        BatchedPurchaseCardAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched purchase card assignment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedPurchaseCardAssignment item : store.list()) {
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
