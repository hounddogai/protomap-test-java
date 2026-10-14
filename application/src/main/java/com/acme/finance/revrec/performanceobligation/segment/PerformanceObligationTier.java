package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.text.Text;

/** A performance obligation tier. Its code is unique within a tenant. */
public final class PerformanceObligationTier {
    private String code;
    private String name;
    private final boolean approved;
    private String reviewer;
    private final String phone;
    private final String label;
    private final String unit;
    private final double ratio;
    private final int tenorDays;
    private int bookingDate;
    private PerformanceObligationTierStatus status;

    public PerformanceObligationTier(
            String code,
            String name,
            boolean approved,
            String reviewer,
            String phone,
            String label,
            String unit,
            double ratio,
            int tenorDays,
            int bookingDate,
            PerformanceObligationTierStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.reviewer = reviewer;
        this.phone = phone;
        this.label = label;
        this.unit = unit;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getPhone() {
        return phone;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public PerformanceObligationTierStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationTierStatus status) {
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

    public boolean canMoveTo(PerformanceObligationTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PerformanceObligationTierStatus.RESOLVED || next == PerformanceObligationTierStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PerformanceObligationTierStatus.RESOLVED || next == PerformanceObligationTierStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PerformanceObligationTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) bookingDate + ratio) * 100.0) / 100.0;
    }

    public PerformanceObligationTier copy() {
        return new PerformanceObligationTier(
                code,
                name,
                approved,
                reviewer,
                phone,
                label,
                unit,
                ratio,
                tenorDays,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
