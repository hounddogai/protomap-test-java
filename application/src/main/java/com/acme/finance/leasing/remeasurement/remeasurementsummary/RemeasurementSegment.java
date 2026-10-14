package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;

/** One remeasurement segment, with what the planners need to act on it. */
public final class RemeasurementSegment {
    private final String code;
    private final String title;
    private final String description;
    private final String currency;
    private final String externalRef;
    private int updatedAt;
    private RemeasurementSegmentStatus status;

    public RemeasurementSegment(
            String code,
            String title,
            String description,
            String currency,
            String externalRef,
            int updatedAt,
            RemeasurementSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.currency = currency;
        this.externalRef = externalRef;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public RemeasurementSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RemeasurementSegmentStatus.GRANTED || next == RemeasurementSegmentStatus.REVOKED;
            }
            case GRANTED -> {
                return next == RemeasurementSegmentStatus.REVOKED || next == RemeasurementSegmentStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public RemeasurementSegment copy() {
        return new RemeasurementSegment(code, title, description, currency, externalRef, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
