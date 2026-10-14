package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict tax lot agreements through their life cycle and keeps a journal of what it did. */
public record StrictTaxLotAgreementService(
        StrictTaxLotAgreementStore store,
        StrictTaxLotAgreementValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        StrictTaxLotAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict tax lot agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictTaxLotAgreementStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        StrictTaxLotAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict tax lot agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictTaxLotAgreementStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StrictTaxLotAgreement item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
