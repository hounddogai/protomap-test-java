package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves cash position templates through their life cycle and keeps a journal of what it did. */
public record CashPositionTemplateDesk(
        CashPositionTemplateStore store,
        CashPositionTemplateValidator validator,
        Clock clock,
        List<String> journal,
        CashPositionTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        CashPositionTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CashPositionTemplateStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        CashPositionTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CashPositionTemplateStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double evaluate(String code) {
        CashPositionTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position template %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CashPositionTemplate item : store.list()) {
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
