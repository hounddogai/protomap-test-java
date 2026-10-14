package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves schedule bundles through their life cycle and keeps a journal of what it did. */
public record ScheduleBundleDesk(
        ScheduleBundleStore store,
        ScheduleBundleValidator validator,
        Clock clock,
        List<String> journal,
        ScheduleBundleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ScheduleBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduleBundleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        ScheduleBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduleBundleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        ScheduleBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule bundle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduleBundle item : store.list()) {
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
