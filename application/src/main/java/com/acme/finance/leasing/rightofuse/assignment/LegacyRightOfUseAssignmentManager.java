package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy right of use assignments through their life cycle and keeps a journal of what it did. */
public record LegacyRightOfUseAssignmentManager(
        LegacyRightOfUseAssignmentStore store,
        LegacyRightOfUseAssignmentValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyRightOfUseAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy right of use assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyRightOfUseAssignmentStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        LegacyRightOfUseAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy right of use assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyRightOfUseAssignmentStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyRightOfUseAssignment item : store.list()) {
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
