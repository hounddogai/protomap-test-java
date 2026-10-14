package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;

/** A submission record as the submission team keeps it. */
public final class SubmissionRecord {
    private final String code;
    private final String label;
    private final boolean active;
    private final int durationMinutes;
    private final String notes;
    private final String timezone;
    private final String name;
    private SubmissionRecordStatus status;

    public SubmissionRecord(
            String code,
            String label,
            boolean active,
            int durationMinutes,
            String notes,
            String timezone,
            String name,
            SubmissionRecordStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.timezone = timezone;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getName() {
        return name;
    }

    public SubmissionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SubmissionRecordStatus.SCHEDULED || next == SubmissionRecordStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public SubmissionRecord copy() {
        return new SubmissionRecord(code, label, active, durationMinutes, notes, timezone, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
