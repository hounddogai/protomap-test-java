package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;

/** A pending limit breach checkpoint as the limit breach team keeps it. */
public final class PendingLimitBreachCheckpoint {
    private final String code;
    private final String label;
    private final boolean archived;
    private final double exposure;
    private final String contactEmail;
    private final int graceDays;
    private final String ownerId;
    private final String notes;
    private final int tenorDays;
    private final int durationMinutes;
    private final int batchSize;
    private PendingLimitBreachCheckpointStatus status;

    public PendingLimitBreachCheckpoint(
            String code,
            String label,
            boolean archived,
            double exposure,
            String contactEmail,
            int graceDays,
            String ownerId,
            String notes,
            int tenorDays,
            int durationMinutes,
            int batchSize,
            PendingLimitBreachCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.exposure = exposure;
        this.contactEmail = contactEmail;
        this.graceDays = graceDays;
        this.ownerId = ownerId;
        this.notes = notes;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PendingLimitBreachCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLimitBreachCheckpointStatus status) {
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

    public boolean canMoveTo(PendingLimitBreachCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingLimitBreachCheckpointStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == PendingLimitBreachCheckpointStatus.ACTIVE || next == PendingLimitBreachCheckpointStatus.CLOSED;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingLimitBreachCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending limit breach checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round(((double) batchSize + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PendingLimitBreachCheckpoint copy() {
        return new PendingLimitBreachCheckpoint(
                code,
                label,
                archived,
                exposure,
                contactEmail,
                graceDays,
                ownerId,
                notes,
                tenorDays,
                durationMinutes,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
