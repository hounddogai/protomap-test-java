package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves attestation segments through their life cycle and keeps a journal of what it did. */
public record AttestationSegmentDesk(
        AttestationSegmentStore store,
        AttestationSegmentValidator validator,
        Clock clock,
        List<String> journal,
        AttestationSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AttestationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AttestationSegmentStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        AttestationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AttestationSegmentStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        AttestationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation segment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AttestationSegment item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
