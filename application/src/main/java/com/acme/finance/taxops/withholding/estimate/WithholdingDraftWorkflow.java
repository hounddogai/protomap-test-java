package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves withholding drafts through their life cycle and keeps a journal of what it did. */
public record WithholdingDraftWorkflow(
        WithholdingDraftStore store,
        WithholdingDraftValidator validator,
        Clock clock,
        List<String> journal,
        WithholdingDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        WithholdingDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WithholdingDraftStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        WithholdingDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WithholdingDraftStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        WithholdingDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding draft %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (WithholdingDraft item : store.list()) {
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
