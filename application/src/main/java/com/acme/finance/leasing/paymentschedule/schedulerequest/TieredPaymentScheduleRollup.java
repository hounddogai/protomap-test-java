package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;

/** A tiered payment schedule rollup as the payment schedule team keeps it. */
public final class TieredPaymentScheduleRollup {
    private final String code;
    private final String title;
    private final double principal;
    private final double approvalLimit;
    private final String notes;
    private final double weight;
    private TieredPaymentScheduleRollupStatus status;

    public TieredPaymentScheduleRollup(
            String code,
            String title,
            double principal,
            double approvalLimit,
            String notes,
            double weight,
            TieredPaymentScheduleRollupStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.approvalLimit = approvalLimit;
        this.notes = notes;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getNotes() {
        return notes;
    }

    public double getWeight() {
        return weight;
    }

    public TieredPaymentScheduleRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPaymentScheduleRollupStatus status) {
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

    public boolean canMoveTo(TieredPaymentScheduleRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TieredPaymentScheduleRollupStatus.DONE || next == TieredPaymentScheduleRollupStatus.FAILED;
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

    public void moveTo(TieredPaymentScheduleRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered payment schedule rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(approvalLimit * weight * 100.0) / 100.0;
    }

    public TieredPaymentScheduleRollup copy() {
        return new TieredPaymentScheduleRollup(code, title, principal, approvalLimit, notes, weight, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
