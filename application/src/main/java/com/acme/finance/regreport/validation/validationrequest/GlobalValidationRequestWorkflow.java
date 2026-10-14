package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global validation requests through their life cycle and keeps a journal of what it did. */
public record GlobalValidationRequestWorkflow(
        GlobalValidationRequestStore store,
        GlobalValidationRequestValidator validator,
        Clock clock,
        List<String> journal,
        GlobalValidationRequestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalValidationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global validation request %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalValidationRequestStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        GlobalValidationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global validation request %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalValidationRequestStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        GlobalValidationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global validation request %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (GlobalValidationRequest item : store.list()) {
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
