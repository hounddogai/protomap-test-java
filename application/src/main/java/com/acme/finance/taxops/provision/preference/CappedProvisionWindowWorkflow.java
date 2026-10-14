package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped provision windows through their life cycle and keeps a journal of what it did. */
public record CappedProvisionWindowWorkflow(
        CappedProvisionWindowStore store,
        CappedProvisionWindowValidator validator,
        Clock clock,
        List<String> journal,
        CappedProvisionWindowEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CappedProvisionWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped provision window %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedProvisionWindowStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void close(String code, String reason) {
        CappedProvisionWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped provision window %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedProvisionWindowStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        CappedProvisionWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped provision window %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (CappedProvisionWindow item : store.list()) {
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
