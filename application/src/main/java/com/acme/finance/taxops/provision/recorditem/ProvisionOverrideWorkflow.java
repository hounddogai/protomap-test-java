package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves provision overrides through their life cycle and keeps a journal of what it did. */
public record ProvisionOverrideWorkflow(
        ProvisionOverrideStore store,
        ProvisionOverrideValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ProvisionOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("provision override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ProvisionOverrideStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        ProvisionOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("provision override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ProvisionOverrideStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ProvisionOverride item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
