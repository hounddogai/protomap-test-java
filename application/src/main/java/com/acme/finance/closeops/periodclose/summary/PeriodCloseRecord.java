package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;

/** One period close record, with what the planners need to act on it. */
public final class PeriodCloseRecord {
    private final String code;
    private final String label;
    private String description;
    private String notes;
    private final boolean visible;
    private final boolean active;
    private final int limit;
    private final String checksum;
    private final double floorValue;
    private PeriodCloseRecordStatus status;

    public PeriodCloseRecord(
            String code,
            String label,
            String description,
            String notes,
            boolean visible,
            boolean active,
            int limit,
            String checksum,
            double floorValue,
            PeriodCloseRecordStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.notes = notes;
        this.visible = visible;
        this.active = active;
        this.limit = limit;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isActive() {
        return active;
    }

    public int getLimit() {
        return limit;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PeriodCloseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseRecordStatus status) {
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

    public boolean canMoveTo(PeriodCloseRecordStatus next) {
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
                return next == PeriodCloseRecordStatus.FAILED;
            }
            case RUNNING -> {
                return next == PeriodCloseRecordStatus.DONE || next == PeriodCloseRecordStatus.FAILED;
            }
            case DONE -> {
                return next == PeriodCloseRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "period close record", code);
    }

    public double projectedValue() {
        return Math.round(((double) limit + floorValue) * 100.0) / 100.0;
    }

    public PeriodCloseRecord copy() {
        return new PeriodCloseRecord(
                code,
                label,
                description,
                notes,
                visible,
                active,
                limit,
                checksum,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
