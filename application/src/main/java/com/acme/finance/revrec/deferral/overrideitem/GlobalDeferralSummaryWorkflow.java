package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global deferral summaries through their life cycle and keeps a journal of what it did. */
public record GlobalDeferralSummaryWorkflow(
        GlobalDeferralSummaryStore store,
        GlobalDeferralSummaryValidator validator,
        Clock clock,
        List<String> journal,
        GlobalDeferralSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        GlobalDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global deferral summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalDeferralSummaryStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        GlobalDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global deferral summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalDeferralSummaryStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        GlobalDeferralSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global deferral summary %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (GlobalDeferralSummary item : store.list()) {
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
