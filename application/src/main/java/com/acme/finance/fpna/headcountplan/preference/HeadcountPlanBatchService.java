package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves headcount plan batches through their life cycle and keeps a journal of what it did. */
public record HeadcountPlanBatchService(
        HeadcountPlanBatchStore store,
        HeadcountPlanBatchValidator validator,
        Clock clock,
        List<String> journal,
        HeadcountPlanBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        HeadcountPlanBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(HeadcountPlanBatchStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        HeadcountPlanBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(HeadcountPlanBatchStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        HeadcountPlanBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan batch %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (HeadcountPlanBatch item : store.list()) {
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
