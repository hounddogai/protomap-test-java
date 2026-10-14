package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close templates through their life cycle and keeps a journal of what it did. */
public record PeriodCloseTemplateDesk(
        PeriodCloseTemplateStore store,
        PeriodCloseTemplateValidator validator,
        Clock clock,
        List<String> journal,
        PeriodCloseTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PeriodCloseTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseTemplateStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        PeriodCloseTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseTemplateStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        PeriodCloseTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close template %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PeriodCloseTemplate item : store.list()) {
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
