package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted validation templates through their life cycle and keeps a journal of what it did. */
public record WeightedValidationTemplateWorkflow(
        WeightedValidationTemplateStore store,
        WeightedValidationTemplateValidator validator,
        Clock clock,
        List<String> journal,
        WeightedValidationTemplateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        WeightedValidationTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted validation template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedValidationTemplateStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        WeightedValidationTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted validation template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedValidationTemplateStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        WeightedValidationTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted validation template %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WeightedValidationTemplate item : store.list()) {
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
