package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary template notices through their life cycle and keeps a journal of what it did. */
public record PrimaryTemplateNoticeCoordinator(
        PrimaryTemplateNoticeStore store,
        PrimaryTemplateNoticeValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryTemplateNoticeEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PrimaryTemplateNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary template notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryTemplateNoticeStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        PrimaryTemplateNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary template notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryTemplateNoticeStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        PrimaryTemplateNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary template notice %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PrimaryTemplateNotice item : store.list()) {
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
