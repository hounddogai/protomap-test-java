package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;

/** A schedule checkpoint as the schedule team keeps it. */
public final class ScheduleCheckpoint {
    private String code;
    private final String label;
    private final String notes;
    private final int graceDays;
    private final double taxRate;
    private final boolean active;
    private int batchSize;
    private int endsAt;
    private ScheduleCheckpointStatus status;

    public ScheduleCheckpoint(
            String code,
            String label,
            String notes,
            int graceDays,
            double taxRate,
            boolean active,
            int batchSize,
            int endsAt,
            ScheduleCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.active = active;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isActive() {
        return active;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public ScheduleCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduleCheckpointStatus.REJECTED || next == ScheduleCheckpointStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduleCheckpointStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduleCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule checkpoint", code);
    }

    public double netTotal() {
        return Math.round((double) endsAt * taxRate * 100.0) / 100.0;
    }

    public ScheduleCheckpoint copy() {
        return new ScheduleCheckpoint(code, label, notes, graceDays, taxRate, active, batchSize, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
