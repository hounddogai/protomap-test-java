package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual policy breach overrides through their life cycle and keeps a journal of what it did. */
public record ManualPolicyBreachOverrideManager(
        ManualPolicyBreachOverrideStore store,
        ManualPolicyBreachOverrideValidator validator,
        Clock clock,
        List<String> journal,
        ManualPolicyBreachOverrideEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ManualPolicyBreachOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualPolicyBreachOverrideStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        ManualPolicyBreachOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualPolicyBreachOverrideStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        ManualPolicyBreachOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach override %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ManualPolicyBreachOverride item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
