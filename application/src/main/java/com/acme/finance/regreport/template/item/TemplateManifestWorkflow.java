package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves template manifests through their life cycle and keeps a journal of what it did. */
public record TemplateManifestWorkflow(
        TemplateManifestStore store,
        TemplateManifestValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        TemplateManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TemplateManifestStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        TemplateManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TemplateManifestStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TemplateManifest item : store.list()) {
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
