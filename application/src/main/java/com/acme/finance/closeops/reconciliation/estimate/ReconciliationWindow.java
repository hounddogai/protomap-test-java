package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a reconciliation window and its current status. */
public final class ReconciliationWindow {
    private final String code;
    private final String label;
    private final double minimum;
    private final double budget;
    private final String notes;
    private final List<String> tags;
    private ReconciliationWindowStatus status;

    public ReconciliationWindow(
            String code,
            String label,
            double minimum,
            double budget,
            String notes,
            List<String> tags,
            ReconciliationWindowStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.budget = budget;
        this.notes = notes;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public List<String> getTags() {
        return tags;
    }

    public ReconciliationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ReconciliationWindowStatus.PENDING || next == ReconciliationWindowStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == ReconciliationWindowStatus.ACTIVE || next == ReconciliationWindowStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReconciliationWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round((minimum + budget) * 100.0) / 100.0;
    }

    public ReconciliationWindow copy() {
        return new ReconciliationWindow(code, label, minimum, budget, notes, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
