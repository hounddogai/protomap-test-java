package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;

/** One scheduled tax lot reservation, with what the planners need to act on it. */
public final class ScheduledTaxLotReservation {
    private final String code;
    private final String title;
    private final int graceDays;
    private final double margin;
    private int createdAt;
    private final boolean pinned;
    private final String entityCode;
    private final double ceiling;
    private final String notes;
    private final double weight;
    private final String country;
    private ScheduledTaxLotReservationStatus status;

    public ScheduledTaxLotReservation(
            String code,
            String title,
            int graceDays,
            double margin,
            int createdAt,
            boolean pinned,
            String entityCode,
            double ceiling,
            String notes,
            double weight,
            String country,
            ScheduledTaxLotReservationStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.margin = margin;
        this.createdAt = createdAt;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.notes = notes;
        this.weight = weight;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMargin() {
        return margin;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public double getWeight() {
        return weight;
    }

    public String getCountry() {
        return country;
    }

    public ScheduledTaxLotReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxLotReservationStatus status) {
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

    public boolean canMoveTo(ScheduledTaxLotReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledTaxLotReservationStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ScheduledTaxLotReservationStatus.SUSPENDED || next == ScheduledTaxLotReservationStatus.CLOSED;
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

    public void moveTo(ScheduledTaxLotReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax lot reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled tax lot reservation", code);
    }

    public double netExposure() {
        return Math.round((ceiling + (double) graceDays) * 100.0) / 100.0;
    }

    public ScheduledTaxLotReservation copy() {
        return new ScheduledTaxLotReservation(
                code,
                title,
                graceDays,
                margin,
                createdAt,
                pinned,
                entityCode,
                ceiling,
                notes,
                weight,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
