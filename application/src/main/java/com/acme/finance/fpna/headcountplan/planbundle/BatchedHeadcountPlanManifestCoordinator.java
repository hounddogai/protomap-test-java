package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched headcount plan manifests through their life cycle and keeps a journal of what it did. */
public record BatchedHeadcountPlanManifestCoordinator(
        BatchedHeadcountPlanManifestStore store,
        BatchedHeadcountPlanManifestValidator validator,
        Clock clock,
        List<String> journal,
        BatchedHeadcountPlanManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedHeadcountPlanManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedHeadcountPlanManifestStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        BatchedHeadcountPlanManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedHeadcountPlanManifestStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        BatchedHeadcountPlanManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan manifest %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedHeadcountPlanManifest item : store.list()) {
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
