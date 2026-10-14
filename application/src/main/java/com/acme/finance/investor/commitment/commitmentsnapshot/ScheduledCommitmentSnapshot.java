package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.text.Text;

/** One scheduled commitment snapshot, with what the planners need to act on it. */
public final class ScheduledCommitmentSnapshot {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private final String timezone;
    private final boolean approved;
    private final int priority;
    private final String entityCode;
    private final int bookingDate;
    private final String label;
    private ScheduledCommitmentSnapshotStatus status;

    public ScheduledCommitmentSnapshot(
            String code,
            String title,
            String fiscalPeriod,
            String timezone,
            boolean approved,
            int priority,
            String entityCode,
            int bookingDate,
            String label,
            ScheduledCommitmentSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.timezone = timezone;
        this.approved = approved;
        this.priority = priority;
        this.entityCode = entityCode;
        this.bookingDate = bookingDate;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getLabel() {
        return label;
    }

    public ScheduledCommitmentSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCommitmentSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledCommitmentSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledCommitmentSnapshotStatus.RESOLVED || next == ScheduledCommitmentSnapshotStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ScheduledCommitmentSnapshotStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == ScheduledCommitmentSnapshotStatus.REOPENED || next == ScheduledCommitmentSnapshotStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCommitmentSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled commitment snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled commitment snapshot", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) priority + (double) bookingDate) * 100.0) / 100.0;
    }

    public ScheduledCommitmentSnapshot copy() {
        return new ScheduledCommitmentSnapshot(
                code,
                title,
                fiscalPeriod,
                timezone,
                approved,
                priority,
                entityCode,
                bookingDate,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
