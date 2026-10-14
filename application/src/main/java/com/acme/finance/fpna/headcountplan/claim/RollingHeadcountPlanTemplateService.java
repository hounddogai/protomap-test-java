package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling headcount plan templates through their life cycle and keeps a journal of what it did. */
public record RollingHeadcountPlanTemplateService(
        RollingHeadcountPlanTemplateStore store,
        RollingHeadcountPlanTemplateValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RollingHeadcountPlanTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling headcount plan template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingHeadcountPlanTemplateStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        RollingHeadcountPlanTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling headcount plan template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingHeadcountPlanTemplateStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingHeadcountPlanTemplate item : store.list()) {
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
