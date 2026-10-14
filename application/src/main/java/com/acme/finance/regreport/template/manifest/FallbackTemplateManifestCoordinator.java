package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback template manifests through their life cycle and keeps a journal of what it did. */
public record FallbackTemplateManifestCoordinator(
        FallbackTemplateManifestStore store,
        FallbackTemplateManifestValidator validator,
        Clock clock,
        List<String> journal,
        FallbackTemplateManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        FallbackTemplateManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback template manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackTemplateManifestStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        FallbackTemplateManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback template manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackTemplateManifestStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        FallbackTemplateManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback template manifest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (FallbackTemplateManifest item : store.list()) {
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
