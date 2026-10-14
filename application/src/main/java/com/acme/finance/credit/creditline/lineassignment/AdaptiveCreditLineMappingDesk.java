package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive credit line mappings through their life cycle and keeps a journal of what it did. */
public record AdaptiveCreditLineMappingDesk(
        AdaptiveCreditLineMappingStore store,
        AdaptiveCreditLineMappingValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveCreditLineMappingEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AdaptiveCreditLineMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive credit line mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveCreditLineMappingStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        AdaptiveCreditLineMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive credit line mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveCreditLineMappingStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        AdaptiveCreditLineMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive credit line mapping %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AdaptiveCreditLineMapping item : store.list()) {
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
