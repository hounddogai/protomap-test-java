package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default template metrics through their life cycle and keeps a journal of what it did. */
public record DefaultTemplateMetricService(
        DefaultTemplateMetricStore store,
        DefaultTemplateMetricValidatorExtra validator,
        Clock clock,
        List<String> journal,
        DefaultTemplateMetricEngineExtra engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        DefaultTemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default template metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultTemplateMetricStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        DefaultTemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default template metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultTemplateMetricStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        DefaultTemplateMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default template metric %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultTemplateMetric item : store.list()) {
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
