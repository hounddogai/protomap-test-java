package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.text.Text;

/** One batched forecast agreement, with what the planners need to act on it. */
public final class BatchedForecastAgreement {
    private String code;
    private String name;
    private String timezone;
    private String invoiceRef;
    private final int limit;
    private final int graceDays;
    private int bookingDate;
    private final double budget;
    private BatchedForecastAgreementStatus status;

    public BatchedForecastAgreement(
            String code,
            String name,
            String timezone,
            String invoiceRef,
            int limit,
            int graceDays,
            int bookingDate,
            double budget,
            BatchedForecastAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.invoiceRef = invoiceRef;
        this.limit = limit;
        this.graceDays = graceDays;
        this.bookingDate = bookingDate;
        this.budget = budget;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getLimit() {
        return limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getBudget() {
        return budget;
    }

    public BatchedForecastAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedForecastAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedForecastAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedForecastAgreementStatus.SCHEDULED || next == BatchedForecastAgreementStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == BatchedForecastAgreementStatus.COMPLETED || next == BatchedForecastAgreementStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedForecastAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched forecast agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round((budget + (double) graceDays) * 100.0) / 100.0;
    }

    public BatchedForecastAgreement copy() {
        return new BatchedForecastAgreement(
                code,
                name,
                timezone,
                invoiceRef,
                limit,
                graceDays,
                bookingDate,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
