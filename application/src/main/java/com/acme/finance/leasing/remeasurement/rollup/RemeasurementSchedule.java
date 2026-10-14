package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;

/** One remeasurement schedule, with what the planners need to act on it. */
public final class RemeasurementSchedule {
    private final String code;
    private final String title;
    private final boolean approved;
    private String reviewer;
    private final double approvalLimit;
    private String notes;
    private final String region;
    private RemeasurementScheduleStatus status;

    public RemeasurementSchedule(
            String code,
            String title,
            boolean approved,
            String reviewer,
            double approvalLimit,
            String notes,
            String region,
            RemeasurementScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.reviewer = reviewer;
        this.approvalLimit = approvalLimit;
        this.notes = notes;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getRegion() {
        return region;
    }

    public RemeasurementScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementScheduleStatus status) {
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

    public boolean canMoveTo(RemeasurementScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementScheduleStatus.READY || next == RemeasurementScheduleStatus.DRAINING;
            }
            case WARMING -> {
                return next == RemeasurementScheduleStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public RemeasurementSchedule copy() {
        return new RemeasurementSchedule(code, title, approved, reviewer, approvalLimit, notes, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
