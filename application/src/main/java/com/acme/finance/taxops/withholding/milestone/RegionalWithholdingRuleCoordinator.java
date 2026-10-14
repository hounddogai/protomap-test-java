package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional withholding rules through their life cycle and keeps a journal of what it did. */
public record RegionalWithholdingRuleCoordinator(
        RegionalWithholdingRuleStore store,
        RegionalWithholdingRuleValidator validator,
        Clock clock,
        List<String> journal,
        RegionalWithholdingRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RegionalWithholdingRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional withholding rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalWithholdingRuleStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        RegionalWithholdingRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional withholding rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalWithholdingRuleStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        RegionalWithholdingRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional withholding rule %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RegionalWithholdingRule item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
