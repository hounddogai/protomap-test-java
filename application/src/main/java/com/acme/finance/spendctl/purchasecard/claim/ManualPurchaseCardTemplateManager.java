package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual purchase card templates through their life cycle and keeps a journal of what it did. */
public record ManualPurchaseCardTemplateManager(
        ManualPurchaseCardTemplateStore store,
        ManualPurchaseCardTemplateValidator validator,
        Clock clock,
        List<String> journal,
        ManualPurchaseCardTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ManualPurchaseCardTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualPurchaseCardTemplateStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        ManualPurchaseCardTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualPurchaseCardTemplateStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        ManualPurchaseCardTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card template %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ManualPurchaseCardTemplate item : store.list()) {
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
