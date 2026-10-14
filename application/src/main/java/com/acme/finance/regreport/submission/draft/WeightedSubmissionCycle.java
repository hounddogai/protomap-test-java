package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;

/** A weighted submission cycle as the submission team keeps it. */
public final class WeightedSubmissionCycle {
    private final String code;
    private String title;
    private int revision;
    private double rate;
    private final double ceiling;
    private final int graceDays;
    private final int priority;
    private final boolean approved;
    private String ledgerCode;
    private final String unit;
    private final int sequence;
    private WeightedSubmissionCycleStatus status;

    public WeightedSubmissionCycle(
            String code,
            String title,
            int revision,
            double rate,
            double ceiling,
            int graceDays,
            int priority,
            boolean approved,
            String ledgerCode,
            String unit,
            int sequence,
            WeightedSubmissionCycleStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.rate = rate;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.priority = priority;
        this.approved = approved;
        this.ledgerCode = ledgerCode;
        this.unit = unit;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getUnit() {
        return unit;
    }

    public int getSequence() {
        return sequence;
    }

    public WeightedSubmissionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSubmissionCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedSubmissionCycleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == WeightedSubmissionCycleStatus.DRAINING || next == WeightedSubmissionCycleStatus.STOPPED;
            }
            case READY -> {
                return next == WeightedSubmissionCycleStatus.DRAINING || next == WeightedSubmissionCycleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == WeightedSubmissionCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WeightedSubmissionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted submission cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "weighted submission cycle", code);
    }

    public double adjustedVolume() {
        return Math.round((double) revision * (double) sequence * 100.0) / 100.0;
    }

    public WeightedSubmissionCycle copy() {
        return new WeightedSubmissionCycle(
                code,
                title,
                revision,
                rate,
                ceiling,
                graceDays,
                priority,
                approved,
                ledgerCode,
                unit,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
