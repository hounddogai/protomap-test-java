package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal accrual assignments through their life cycle and keeps a journal of what it did. */
public record SeasonalAccrualAssignmentWorkflow(
        SeasonalAccrualAssignmentStore store,
        SeasonalAccrualAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalAccrualAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SeasonalAccrualAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal accrual assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalAccrualAssignmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        SeasonalAccrualAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal accrual assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalAccrualAssignmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        SeasonalAccrualAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal accrual assignment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (SeasonalAccrualAssignment item : store.list()) {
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
