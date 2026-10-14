package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;

/** A payment schedule record. Its code is unique within a tenant. */
public final class PaymentScheduleRecord {
    private final String code;
    private final String label;
    private String invoiceRef;
    private String country;
    private final double budget;
    private double minimum;
    private final double threshold;
    private int attempts;
    private final double ratio;
    private final int retries;
    private PaymentScheduleRecordStatus status;

    public PaymentScheduleRecord(
            String code,
            String label,
            String invoiceRef,
            String country,
            double budget,
            double minimum,
            double threshold,
            int attempts,
            double ratio,
            int retries,
            PaymentScheduleRecordStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.budget = budget;
        this.minimum = minimum;
        this.threshold = threshold;
        this.attempts = attempts;
        this.ratio = ratio;
        this.retries = retries;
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

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getBudget() {
        return budget;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getRatio() {
        return ratio;
    }

    public int getRetries() {
        return retries;
    }

    public PaymentScheduleRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleRecordStatus status) {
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

    public boolean canMoveTo(PaymentScheduleRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PaymentScheduleRecordStatus.REVOKED;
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
                return next == PaymentScheduleRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round((threshold + (double) attempts) * 100.0) / 100.0;
    }

    public PaymentScheduleRecord copy() {
        return new PaymentScheduleRecord(
                code,
                label,
                invoiceRef,
                country,
                budget,
                minimum,
                threshold,
                attempts,
                ratio,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
