package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;

/** A primary payment schedule rollup as the payment schedule team keeps it. */
public final class PrimaryPaymentScheduleRollup {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String contactEmail;
    private final double ratio;
    private final int quantity;
    private final double approvalLimit;
    private final String source;
    private PrimaryPaymentScheduleRollupStatus status;

    public PrimaryPaymentScheduleRollup(
            String code,
            String name,
            double taxRate,
            String contactEmail,
            double ratio,
            int quantity,
            double approvalLimit,
            String source,
            PrimaryPaymentScheduleRollupStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.contactEmail = contactEmail;
        this.ratio = ratio;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRatio() {
        return ratio;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public PrimaryPaymentScheduleRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPaymentScheduleRollupStatus status) {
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

    public boolean canMoveTo(PrimaryPaymentScheduleRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PrimaryPaymentScheduleRollupStatus.DONE || next == PrimaryPaymentScheduleRollupStatus.FAILED;
            }
            case RUNNING -> {
                return next == PrimaryPaymentScheduleRollupStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPaymentScheduleRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary payment schedule rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round((taxRate + (double) quantity) * 100.0) / 100.0;
    }

    public PrimaryPaymentScheduleRollup copy() {
        return new PrimaryPaymentScheduleRollup(
                code,
                name,
                taxRate,
                contactEmail,
                ratio,
                quantity,
                approvalLimit,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
