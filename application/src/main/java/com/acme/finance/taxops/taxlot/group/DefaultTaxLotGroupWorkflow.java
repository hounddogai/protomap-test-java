package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default tax lot groups through their life cycle and keeps a journal of what it did. */
public record DefaultTaxLotGroupWorkflow(
        DefaultTaxLotGroupStore store,
        DefaultTaxLotGroupValidator validator,
        Clock clock,
        List<String> journal,
        DefaultTaxLotGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultTaxLotGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default tax lot group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultTaxLotGroupStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        DefaultTaxLotGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default tax lot group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultTaxLotGroupStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultTaxLotGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default tax lot group %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultTaxLotGroup item : store.list()) {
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
