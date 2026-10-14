package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves template metrics through their life cycle and keeps a journal of what it did. */
public record TemplateMetricDesk(
        TemplateMetricStore store,
        TemplateMetricValidator validator,
        Clock clock,
        List<String> journal,
        TemplateMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        TemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TemplateMetricStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        TemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TemplateMetricStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        TemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template metric %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TemplateMetric item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
