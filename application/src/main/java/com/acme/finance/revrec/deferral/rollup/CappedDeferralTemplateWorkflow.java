package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped deferral templates through their life cycle and keeps a journal of what it did. */
public record CappedDeferralTemplateWorkflow(
        CappedDeferralTemplateStore store,
        CappedDeferralTemplateValidator validator,
        Clock clock,
        List<String> journal,
        CappedDeferralTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CappedDeferralTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped deferral template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedDeferralTemplateStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        CappedDeferralTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped deferral template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedDeferralTemplateStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        CappedDeferralTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped deferral template %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CappedDeferralTemplate item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
