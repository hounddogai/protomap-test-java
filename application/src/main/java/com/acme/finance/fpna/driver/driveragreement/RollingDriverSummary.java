package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.text.Text;

/** A rolling driver summary. Its code is unique within a tenant. */
public final class RollingDriverSummary {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final double cost;
    private final int graceDays;
    private final int bookingDate;
    private final String reviewer;
    private RollingDriverSummaryStatus status;

    public RollingDriverSummary(
            String code,
            String label,
            String invoiceRef,
            double cost,
            int graceDays,
            int bookingDate,
            String reviewer,
            RollingDriverSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.cost = cost;
        this.graceDays = graceDays;
        this.bookingDate = bookingDate;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getCost() {
        return cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public RollingDriverSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDriverSummaryStatus status) {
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

    public boolean canMoveTo(RollingDriverSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingDriverSummaryStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RollingDriverSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling driver summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling driver summary", code);
    }

    public double netVolume() {
        return Math.round(((double) bookingDate + (double) graceDays) * 100.0) / 100.0;
    }

    public RollingDriverSummary copy() {
        return new RollingDriverSummary(code, label, invoiceRef, cost, graceDays, bookingDate, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
