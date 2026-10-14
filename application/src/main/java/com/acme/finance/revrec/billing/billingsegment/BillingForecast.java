package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;

/** The record of a billing forecast and its current status. */
public final class BillingForecast {
    private final String code;
    private String title;
    private final double taxRate;
    private String source;
    private final double score;
    private int bookingDate;
    private BillingForecastStatus status;

    public BillingForecast(
            String code,
            String title,
            double taxRate,
            String source,
            double score,
            int bookingDate,
            BillingForecastStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.source = source;
        this.score = score;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getScore() {
        return score;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public BillingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(BillingForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BillingForecastStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BillingForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BillingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "billing forecast", code);
    }

    public double effectiveLoad() {
        return Math.round((taxRate - (double) bookingDate) * 100.0) / 100.0;
    }

    public BillingForecast copy() {
        return new BillingForecast(code, title, taxRate, source, score, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
