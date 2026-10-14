package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy schedule manifests through their life cycle and keeps a journal of what it did. */
public record LegacyScheduleManifestCoordinator(
        LegacyScheduleManifestStore store,
        LegacyScheduleManifestValidator validator,
        Clock clock,
        List<String> journal,
        LegacyScheduleManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy schedule manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyScheduleManifestStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        LegacyScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy schedule manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyScheduleManifestStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        LegacyScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy schedule manifest %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyScheduleManifest item : store.list()) {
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
