package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling right of use records through their life cycle and keeps a journal of what it did. */
public record RollingRightOfUseRecordDesk(
        RollingRightOfUseRecordStore store,
        RollingRightOfUseRecordValidator validator,
        Clock clock,
        List<String> journal,
        RollingRightOfUseRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RollingRightOfUseRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling right of use record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingRightOfUseRecordStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        RollingRightOfUseRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling right of use record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingRightOfUseRecordStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        RollingRightOfUseRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling right of use record %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingRightOfUseRecord item : store.list()) {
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
