package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual right of use audits through their life cycle and keeps a journal of what it did. */
public record ManualRightOfUseAuditService(
        ManualRightOfUseAuditStore store,
        ManualRightOfUseAuditValidator validator,
        Clock clock,
        List<String> journal,
        ManualRightOfUseAuditEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ManualRightOfUseAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual right of use audit %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualRightOfUseAuditStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        ManualRightOfUseAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual right of use audit %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualRightOfUseAuditStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        ManualRightOfUseAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual right of use audit %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualRightOfUseAudit item : store.list()) {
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
