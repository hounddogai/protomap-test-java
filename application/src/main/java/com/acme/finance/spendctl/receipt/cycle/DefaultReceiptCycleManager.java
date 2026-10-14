package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default receipt cycles through their life cycle and keeps a journal of what it did. */
public record DefaultReceiptCycleManager(
        DefaultReceiptCycleStore store,
        DefaultReceiptCycleValidator validator,
        Clock clock,
        List<String> journal,
        DefaultReceiptCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultReceiptCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default receipt cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultReceiptCycleStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        DefaultReceiptCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default receipt cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultReceiptCycleStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultReceiptCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default receipt cycle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (DefaultReceiptCycle item : store.list()) {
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
