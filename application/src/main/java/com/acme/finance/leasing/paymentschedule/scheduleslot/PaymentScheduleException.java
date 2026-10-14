package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;

/** One payment schedule exception, with what the planners need to act on it. */
public final class PaymentScheduleException {
    private final String code;
    private final String title;
    private final String unit;
    private final double fxRate;
    private final int bookingDate;
    private final double principal;
    private final String channel;
    private final double discount;
    private final double score;
    private final String invoiceRef;
    private PaymentScheduleExceptionStatus status;

    public PaymentScheduleException(
            String code,
            String title,
            String unit,
            double fxRate,
            int bookingDate,
            double principal,
            String channel,
            double discount,
            double score,
            String invoiceRef,
            PaymentScheduleExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.fxRate = fxRate;
        this.bookingDate = bookingDate;
        this.principal = principal;
        this.channel = channel;
        this.discount = discount;
        this.score = score;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public double getScore() {
        return score;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PaymentScheduleExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PaymentScheduleExceptionStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PaymentScheduleExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(score * (double) bookingDate * 100.0) / 100.0;
    }

    public PaymentScheduleException copy() {
        return new PaymentScheduleException(
                code,
                title,
                unit,
                fxRate,
                bookingDate,
                principal,
                channel,
                discount,
                score,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
