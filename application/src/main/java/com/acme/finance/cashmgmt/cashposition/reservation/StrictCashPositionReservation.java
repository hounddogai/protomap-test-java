package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.text.Text;

/** A strict cash position reservation as the cash position team keeps it. */
public final class StrictCashPositionReservation {
    private String code;
    private String label;
    private int createdAt;
    private final boolean active;
    private final String description;
    private int revision;
    private StrictCashPositionReservationStatus status;

    public StrictCashPositionReservation(
            String code,
            String label,
            int createdAt,
            boolean active,
            String description,
            int revision,
            StrictCashPositionReservationStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.active = active;
        this.description = description;
        this.revision = revision;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getDescription() {
        return description;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public StrictCashPositionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCashPositionReservationStatus status) {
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

    public boolean canMoveTo(StrictCashPositionReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StrictCashPositionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict cash position reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round(((double) createdAt - (double) revision) * 100.0) / 100.0;
    }

    public StrictCashPositionReservation copy() {
        return new StrictCashPositionReservation(code, label, createdAt, active, description, revision, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
