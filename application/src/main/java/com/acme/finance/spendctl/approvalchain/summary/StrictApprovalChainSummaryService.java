package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict approval chain summaries through their life cycle and keeps a journal of what it did. */
public record StrictApprovalChainSummaryService(
        StrictApprovalChainSummaryStore store,
        StrictApprovalChainSummaryValidator validator,
        Clock clock,
        List<String> journal,
        StrictApprovalChainSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        StrictApprovalChainSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict approval chain summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictApprovalChainSummaryStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        StrictApprovalChainSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict approval chain summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictApprovalChainSummaryStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        StrictApprovalChainSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict approval chain summary %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (StrictApprovalChainSummary item : store.list()) {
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
