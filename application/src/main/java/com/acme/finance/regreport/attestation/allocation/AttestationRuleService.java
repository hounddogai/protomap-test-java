package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves attestation rules through their life cycle and keeps a journal of what it did. */
public record AttestationRuleService(
        AttestationRuleStore store,
        AttestationRuleValidator validator,
        Clock clock,
        List<String> journal,
        AttestationRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AttestationRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AttestationRuleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        AttestationRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AttestationRuleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        AttestationRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation rule %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AttestationRule item : store.list()) {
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
