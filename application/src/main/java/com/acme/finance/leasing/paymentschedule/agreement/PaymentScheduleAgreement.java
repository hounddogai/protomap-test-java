package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.text.Text;

/** One payment schedule agreement, with what the planners need to act on it. */
public final class PaymentScheduleAgreement {
    private final String code;
    private final String label;
    private final String currency;
    private final String invoiceRef;
    private final int windowDays;
    private final int retries;
    private final String ledgerCode;
    private final String unit;
    private PaymentScheduleAgreementStatus status;

    public PaymentScheduleAgreement(
            String code,
            String label,
            String currency,
            String invoiceRef,
            int windowDays,
            int retries,
            String ledgerCode,
            String unit,
            PaymentScheduleAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.invoiceRef = invoiceRef;
        this.windowDays = windowDays;
        this.retries = retries;
        this.ledgerCode = ledgerCode;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getUnit() {
        return unit;
    }

    public PaymentScheduleAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleAgreementStatus status) {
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

    public boolean canMoveTo(PaymentScheduleAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PaymentScheduleAgreementStatus.COMPLETED || next == PaymentScheduleAgreementStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PaymentScheduleAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "payment schedule agreement", code);
    }

    public double netValue() {
        return Math.round(((double) windowDays + (double) retries) * 100.0) / 100.0;
    }

    public PaymentScheduleAgreement copy() {
        return new PaymentScheduleAgreement(
                code,
                label,
                currency,
                invoiceRef,
                windowDays,
                retries,
                ledgerCode,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
