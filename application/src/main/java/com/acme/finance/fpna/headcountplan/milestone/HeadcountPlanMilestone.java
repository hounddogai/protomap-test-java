package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;

/** A headcount plan milestone. Its code is unique within a tenant. */
public final class HeadcountPlanMilestone {
    private String code;
    private String title;
    private final int tenorDays;
    private double minimum;
    private final double ceiling;
    private final String invoiceRef;
    private final int bookingDate;
    private HeadcountPlanMilestoneStatus status;

    public HeadcountPlanMilestone(
            String code,
            String title,
            int tenorDays,
            double minimum,
            double ceiling,
            String invoiceRef,
            int bookingDate,
            HeadcountPlanMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.invoiceRef = invoiceRef;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public HeadcountPlanMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanMilestoneStatus status) {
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

    public boolean canMoveTo(HeadcountPlanMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == HeadcountPlanMilestoneStatus.REOPENED || next == HeadcountPlanMilestoneStatus.ARCHIVED;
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

    public void moveTo(HeadcountPlanMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "headcount plan milestone", code);
    }

    public double projectedExposure() {
        return Math.round(((double) bookingDate + ceiling) * 100.0) / 100.0;
    }

    public HeadcountPlanMilestone copy() {
        return new HeadcountPlanMilestone(code, title, tenorDays, minimum, ceiling, invoiceRef, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
