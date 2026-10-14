package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled submission profile and its current status. */
public final class ScheduledSubmissionProfile {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final int tenorDays;
    private final String segment;
    private ScheduledSubmissionProfileStatus status;

    public ScheduledSubmissionProfile(
            String code,
            String label,
            boolean pinned,
            int tenorDays,
            String segment,
            ScheduledSubmissionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.tenorDays = tenorDays;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSegment() {
        return segment;
    }

    public ScheduledSubmissionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledSubmissionProfileStatus status) {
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

    public boolean canMoveTo(ScheduledSubmissionProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledSubmissionProfileStatus.IN_PROGRESS || next == ScheduledSubmissionProfileStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ScheduledSubmissionProfileStatus.IN_PROGRESS;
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

    public void moveTo(ScheduledSubmissionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled submission profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public ScheduledSubmissionProfile copy() {
        return new ScheduledSubmissionProfile(code, label, pinned, tenorDays, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
