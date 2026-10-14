package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback payment schedule manifests through their life cycle and keeps a journal of what it did. */
public record FallbackPaymentScheduleManifestService(
        FallbackPaymentScheduleManifestStore store,
        FallbackPaymentScheduleManifestValidator validator,
        Clock clock,
        List<String> journal,
        FallbackPaymentScheduleManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackPaymentScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback payment schedule manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackPaymentScheduleManifestStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        FallbackPaymentScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback payment schedule manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackPaymentScheduleManifestStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackPaymentScheduleManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback payment schedule manifest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackPaymentScheduleManifest item : store.list()) {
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
