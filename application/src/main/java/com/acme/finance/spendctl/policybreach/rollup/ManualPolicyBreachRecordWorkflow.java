package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual policy breach records through their life cycle and keeps a journal of what it did. */
public record ManualPolicyBreachRecordWorkflow(
        ManualPolicyBreachRecordStore store,
        ManualPolicyBreachRecordValidator validator,
        Clock clock,
        List<String> journal,
        ManualPolicyBreachRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ManualPolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualPolicyBreachRecordStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        ManualPolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualPolicyBreachRecordStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        ManualPolicyBreachRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual policy breach record %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualPolicyBreachRecord item : store.list()) {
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
