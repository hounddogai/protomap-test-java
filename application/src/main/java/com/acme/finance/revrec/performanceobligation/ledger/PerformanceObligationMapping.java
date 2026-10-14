package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;

/** One performance obligation mapping, with what the planners need to act on it. */
public final class PerformanceObligationMapping {
    private final String code;
    private final String title;
    private final int sequence;
    private final boolean approved;
    private final String unit;
    private final String entityCode;
    private final int priority;
    private final int bookingDate;
    private final String region;
    private PerformanceObligationMappingStatus status;

    public PerformanceObligationMapping(
            String code,
            String title,
            int sequence,
            boolean approved,
            String unit,
            String entityCode,
            int priority,
            int bookingDate,
            String region,
            PerformanceObligationMappingStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.approved = approved;
        this.unit = unit;
        this.entityCode = entityCode;
        this.priority = priority;
        this.bookingDate = bookingDate;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getUnit() {
        return unit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getPriority() {
        return priority;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getRegion() {
        return region;
    }

    public PerformanceObligationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PerformanceObligationMappingStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationMappingStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation mapping", code);
    }

    public double netExposure() {
        return Math.round((double) bookingDate * (double) sequence * 100.0) / 100.0;
    }

    public PerformanceObligationMapping copy() {
        return new PerformanceObligationMapping(
                code,
                title,
                sequence,
                approved,
                unit,
                entityCode,
                priority,
                bookingDate,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
