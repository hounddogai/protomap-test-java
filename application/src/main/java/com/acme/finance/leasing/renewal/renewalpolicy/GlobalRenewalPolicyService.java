package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global renewal policies through their life cycle and keeps a journal of what it did. */
public record GlobalRenewalPolicyService(
        GlobalRenewalPolicyStore store,
        GlobalRenewalPolicyValidator validator,
        Clock clock,
        List<String> journal,
        GlobalRenewalPolicyEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        GlobalRenewalPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global renewal policy %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalRenewalPolicyStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        GlobalRenewalPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global renewal policy %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalRenewalPolicyStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        GlobalRenewalPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global renewal policy %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalRenewalPolicy item : store.list()) {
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
