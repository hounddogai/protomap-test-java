package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement review and its current status. */
public final class RemeasurementReview {
    private final String code;
    private final String title;
    private final int tenorDays;
    private int endsAt;
    private final String ledgerCode;
    private final int capacity;
    private final String description;
    private final String unit;
    private final int startsAt;
    private RemeasurementReviewStatus status;

    public RemeasurementReview(
            String code,
            String title,
            int tenorDays,
            int endsAt,
            String ledgerCode,
            int capacity,
            String description,
            String unit,
            int startsAt,
            RemeasurementReviewStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.endsAt = endsAt;
        this.ledgerCode = ledgerCode;
        this.capacity = capacity;
        this.description = description;
        this.unit = unit;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public String getUnit() {
        return unit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public RemeasurementReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RemeasurementReviewStatus.IN_REVIEW || next == RemeasurementReviewStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RemeasurementReviewStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) startsAt * (double) capacity * 100.0) / 100.0;
    }

    public RemeasurementReview copy() {
        return new RemeasurementReview(
                code,
                title,
                tenorDays,
                endsAt,
                ledgerCode,
                capacity,
                description,
                unit,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
