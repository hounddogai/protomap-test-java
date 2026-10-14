package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional receipt rules through their life cycle and keeps a journal of what it did. */
public record RegionalReceiptRuleCoordinator(
        RegionalReceiptRuleStore store,
        RegionalReceiptRuleValidator validator,
        Clock clock,
        List<String> journal,
        RegionalReceiptRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RegionalReceiptRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional receipt rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalReceiptRuleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        RegionalReceiptRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional receipt rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalReceiptRuleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        RegionalReceiptRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional receipt rule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RegionalReceiptRule item : store.list()) {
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
