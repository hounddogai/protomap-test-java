package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a sweep request and its current status. */
public final class SweepRequest {
    private final String code;
    private final String title;
    private final double maximum;
    private double minimum;
    private int batchSize;
    private final double amount;
    private final int bookingDate;
    private final String locale;
    private final double interestRate;
    private String unit;
    private SweepRequestStatus status;

    public SweepRequest(
            String code,
            String title,
            double maximum,
            double minimum,
            int batchSize,
            double amount,
            int bookingDate,
            String locale,
            double interestRate,
            String unit,
            SweepRequestStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.minimum = minimum;
        this.batchSize = batchSize;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.locale = locale;
        this.interestRate = interestRate;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getLocale() {
        return locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public SweepRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SweepRequestStatus status) {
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

    public boolean canMoveTo(SweepRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SweepRequestStatus.GRANTED || next == SweepRequestStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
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

    public void moveTo(SweepRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep request", code);
    }

    public double netValue() {
        return Math.round((double) bookingDate * (double) batchSize * 100.0) / 100.0;
    }

    public SweepRequest copy() {
        return new SweepRequest(
                code,
                title,
                maximum,
                minimum,
                batchSize,
                amount,
                bookingDate,
                locale,
                interestRate,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
