package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;

/** The record of a right of use override and its current status. */
public final class RightOfUseOverride {
    private String code;
    private String label;
    private final double minimum;
    private double threshold;
    private double budget;
    private final String segment;
    private int bookingDate;
    private RightOfUseOverrideStatus status;

    public RightOfUseOverride(
            String code,
            String label,
            double minimum,
            double threshold,
            double budget,
            String segment,
            int bookingDate,
            RightOfUseOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.threshold = threshold;
        this.budget = budget;
        this.segment = segment;
        this.bookingDate = bookingDate;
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

    public double getMinimum() {
        return minimum;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getSegment() {
        return segment;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public RightOfUseOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseOverrideStatus status) {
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

    public boolean canMoveTo(RightOfUseOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RightOfUseOverrideStatus.PUBLISHED || next == RightOfUseOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RightOfUseOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "right of use override", code);
    }

    public double effectiveTotal() {
        return Math.round((budget + minimum) * 100.0) / 100.0;
    }

    public RightOfUseOverride copy() {
        return new RightOfUseOverride(code, label, minimum, threshold, budget, segment, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
