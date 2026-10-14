package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;

/** One reconciliation exception, with what the planners need to act on it. */
public final class ReconciliationException {
    private String code;
    private final String label;
    private int expiresAt;
    private final boolean active;
    private final int graceDays;
    private String notes;
    private String checksum;
    private final double cost;
    private final boolean archived;
    private ReconciliationExceptionStatus status;

    public ReconciliationException(
            String code,
            String label,
            int expiresAt,
            boolean active,
            int graceDays,
            String notes,
            String checksum,
            double cost,
            boolean archived,
            ReconciliationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.active = active;
        this.graceDays = graceDays;
        this.notes = notes;
        this.checksum = checksum;
        this.cost = cost;
        this.archived = archived;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getCost() {
        return cost;
    }

    public boolean isArchived() {
        return archived;
    }

    public ReconciliationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationExceptionStatus status) {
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

    public boolean canMoveTo(ReconciliationExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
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

    public void moveTo(ReconciliationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round(((double) graceDays - cost) * 100.0) / 100.0;
    }

    public ReconciliationException copy() {
        return new ReconciliationException(
                code,
                label,
                expiresAt,
                active,
                graceDays,
                notes,
                checksum,
                cost,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
