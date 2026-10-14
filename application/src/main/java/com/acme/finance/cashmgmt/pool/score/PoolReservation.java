package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;

/** A pool reservation as the pool team keeps it. */
public final class PoolReservation {
    private final String code;
    private final String name;
    private int updatedAt;
    private final double rate;
    private final String timezone;
    private final String title;
    private final double ratio;
    private final String entityCode;
    private final String description;
    private final String ownerId;
    private final boolean visible;
    private PoolReservationStatus status;

    public PoolReservation(
            String code,
            String name,
            int updatedAt,
            double rate,
            String timezone,
            String title,
            double ratio,
            String entityCode,
            String description,
            String ownerId,
            boolean visible,
            PoolReservationStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.rate = rate;
        this.timezone = timezone;
        this.title = title;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.description = description;
        this.ownerId = ownerId;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRate() {
        return rate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isVisible() {
        return visible;
    }

    public PoolReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PoolReservationStatus status) {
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

    public boolean canMoveTo(PoolReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == PoolReservationStatus.DONE || next == PoolReservationStatus.FAILED;
            }
            case QUEUED -> {
                return next == PoolReservationStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PoolReservationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PoolReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round((ratio - (double) updatedAt) * 100.0) / 100.0;
    }

    public PoolReservation copy() {
        return new PoolReservation(
                code,
                name,
                updatedAt,
                rate,
                timezone,
                title,
                ratio,
                entityCode,
                description,
                ownerId,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
