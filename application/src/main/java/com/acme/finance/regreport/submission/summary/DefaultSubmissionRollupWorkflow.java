package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default submission rollups through their life cycle and keeps a journal of what it did. */
public record DefaultSubmissionRollupWorkflow(
        DefaultSubmissionRollupStore store,
        DefaultSubmissionRollupValidator validator,
        Clock clock,
        List<String> journal,
        DefaultSubmissionRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultSubmissionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default submission rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultSubmissionRollupStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        DefaultSubmissionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default submission rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultSubmissionRollupStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        DefaultSubmissionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default submission rollup %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultSubmissionRollup item : store.list()) {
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
