package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;

/** A scheduled payment schedule record as the payment schedule team keeps it. */
public final class ScheduledPaymentScheduleRecord {
    private final String code;
    private final String label;
    private final String counterparty;
    private final int retries;
    private final double rate;
    private double discount;
    private String source;
    private int bookingDate;
    private final String description;
    private final int attempts;
    private final String invoiceRef;
    private ScheduledPaymentScheduleRecordStatus status;

    public ScheduledPaymentScheduleRecord(
            String code,
            String label,
            String counterparty,
            int retries,
            double rate,
            double discount,
            String source,
            int bookingDate,
            String description,
            int attempts,
            String invoiceRef,
            ScheduledPaymentScheduleRecordStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.retries = retries;
        this.rate = rate;
        this.discount = discount;
        this.source = source;
        this.bookingDate = bookingDate;
        this.description = description;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getRetries() {
        return retries;
    }

    public double getRate() {
        return rate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ScheduledPaymentScheduleRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPaymentScheduleRecordStatus status) {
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

    public boolean canMoveTo(ScheduledPaymentScheduleRecordStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledPaymentScheduleRecordStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScheduledPaymentScheduleRecordStatus.REOPENED || next == ScheduledPaymentScheduleRecordStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ScheduledPaymentScheduleRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPaymentScheduleRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled payment schedule record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((rate - (double) retries) * 100.0) / 100.0;
    }

    public ScheduledPaymentScheduleRecord copy() {
        return new ScheduledPaymentScheduleRecord(
                code,
                label,
                counterparty,
                retries,
                rate,
                discount,
                source,
                bookingDate,
                description,
                attempts,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
