package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves schedule rules through their life cycle and keeps a journal of what it did. */
public record ScheduleRuleCoordinator(
        ScheduleRuleStore store,
        ScheduleRuleValidator validator,
        Clock clock,
        List<String> journal,
        ScheduleRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduleRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduleRuleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        ScheduleRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduleRuleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        ScheduleRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("schedule rule %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduleRule item : store.list()) {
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
