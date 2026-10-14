package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.text.Text;

/** One payment schedule request, with what the planners need to act on it. */
public final class PaymentScheduleRequest {
    private final String code;
    private final String label;
    private int revision;
    private final double ceiling;
    private final String description;
    private final double taxRate;
    private final String ledgerCode;
    private final double discount;
    private PaymentScheduleRequestStatus status;

    public PaymentScheduleRequest(
            String code,
            String label,
            int revision,
            double ceiling,
            String description,
            double taxRate,
            String ledgerCode,
            double discount,
            PaymentScheduleRequestStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.ceiling = ceiling;
        this.description = description;
        this.taxRate = taxRate;
        this.ledgerCode = ledgerCode;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getDiscount() {
        return discount;
    }

    public PaymentScheduleRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleRequestStatus next) {
        switch (status) {
            case NEW -> {
                return next == PaymentScheduleRequestStatus.QUEUED || next == PaymentScheduleRequestStatus.FAILED;
            }
            case QUEUED -> {
                return next == PaymentScheduleRequestStatus.RUNNING || next == PaymentScheduleRequestStatus.FAILED;
            }
            case RUNNING -> {
                return next == PaymentScheduleRequestStatus.FAILED;
            }
            case DONE -> {
                return next == PaymentScheduleRequestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((taxRate + discount) * 100.0) / 100.0;
    }

    public PaymentScheduleRequest copy() {
        return new PaymentScheduleRequest(
                code,
                label,
                revision,
                ceiling,
                description,
                taxRate,
                ledgerCode,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
