package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;

/** A commitment audit as the commitment team keeps it. */
public final class CommitmentAudit {
    private final String code;
    private final String name;
    private final String unit;
    private final String externalRef;
    private final int durationMinutes;
    private final double maximum;
    private final String notes;
    private final String title;
    private final double rate;
    private CommitmentAuditStatus status;

    public CommitmentAudit(
            String code,
            String name,
            String unit,
            String externalRef,
            int durationMinutes,
            double maximum,
            String notes,
            String title,
            double rate,
            CommitmentAuditStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.maximum = maximum;
        this.notes = notes;
        this.title = title;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getNotes() {
        return notes;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public CommitmentAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CommitmentAuditStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "commitment audit", code);
    }

    public double projectedLoad() {
        return Math.round(rate * (double) durationMinutes * 100.0) / 100.0;
    }

    public CommitmentAudit copy() {
        return new CommitmentAudit(code, name, unit, externalRef, durationMinutes, maximum, notes, title, rate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
