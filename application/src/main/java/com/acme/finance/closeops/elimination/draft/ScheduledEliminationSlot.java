package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled elimination slot and its current status. */
public final class ScheduledEliminationSlot {
    private final String code;
    private final String label;
    private final String summary;
    private final double threshold;
    private final String fiscalPeriod;
    private final boolean pinned;
    private final double budget;
    private ScheduledEliminationSlotStatus status;

    public ScheduledEliminationSlot(
            String code,
            String label,
            String summary,
            double threshold,
            String fiscalPeriod,
            boolean pinned,
            double budget,
            ScheduledEliminationSlotStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.pinned = pinned;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public ScheduledEliminationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledEliminationSlotStatus status) {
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

    public boolean canMoveTo(ScheduledEliminationSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledEliminationSlotStatus.PENDING || next == ScheduledEliminationSlotStatus.CLOSED;
            }
            case PENDING -> {
                return next == ScheduledEliminationSlotStatus.SUSPENDED || next == ScheduledEliminationSlotStatus.CLOSED;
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
                return next == ScheduledEliminationSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledEliminationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled elimination slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled elimination slot", code);
    }

    public double weightedValue() {
        return Math.round(threshold * budget * 100.0) / 100.0;
    }

    public ScheduledEliminationSlot copy() {
        return new ScheduledEliminationSlot(code, label, summary, threshold, fiscalPeriod, pinned, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
