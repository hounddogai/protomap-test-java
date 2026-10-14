package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted exposure templates through their life cycle and keeps a journal of what it did. */
public record WeightedExposureTemplateCoordinator(
        WeightedExposureTemplateStore store,
        WeightedExposureTemplateValidator validator,
        Clock clock,
        List<String> journal,
        WeightedExposureTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WeightedExposureTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted exposure template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedExposureTemplateStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        WeightedExposureTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted exposure template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedExposureTemplateStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        WeightedExposureTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted exposure template %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (WeightedExposureTemplate item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
