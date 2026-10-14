package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive driver windows through their life cycle and keeps a journal of what it did. */
public record AdaptiveDriverWindowCoordinator(
        AdaptiveDriverWindowStore store,
        AdaptiveDriverWindowValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveDriverWindowEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AdaptiveDriverWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive driver window %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveDriverWindowStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        AdaptiveDriverWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive driver window %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveDriverWindowStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        AdaptiveDriverWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive driver window %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptiveDriverWindow item : store.list()) {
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
