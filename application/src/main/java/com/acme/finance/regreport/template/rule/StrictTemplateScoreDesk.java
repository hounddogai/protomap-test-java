package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict template scores through their life cycle and keeps a journal of what it did. */
public record StrictTemplateScoreDesk(
        StrictTemplateScoreStore store,
        StrictTemplateScoreValidator validator,
        Clock clock,
        List<String> journal,
        StrictTemplateScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        StrictTemplateScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict template score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictTemplateScoreStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        StrictTemplateScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict template score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictTemplateScoreStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        StrictTemplateScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict template score %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (StrictTemplateScore item : store.list()) {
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
