package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.text.Text;

/** The record of a accrual adjustment and its current status. */
public final class AccrualAdjustment {
    private String code;
    private final String name;
    private final double maximum;
    private final boolean archived;
    private String glAccount;
    private final int valueDate;
    private final boolean visible;
    private final double approvalLimit;
    private final double rate;
    private final int windowDays;
    private AccrualAdjustmentStatus status;

    public AccrualAdjustment(
            String code,
            String name,
            double maximum,
            boolean archived,
            String glAccount,
            int valueDate,
            boolean visible,
            double approvalLimit,
            double rate,
            int windowDays,
            AccrualAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.archived = archived;
        this.glAccount = glAccount;
        this.valueDate = valueDate;
        this.visible = visible;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
        this.windowDays = windowDays;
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

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public AccrualAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualAdjustmentStatus status) {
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

    public boolean canMoveTo(AccrualAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AccrualAdjustmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == AccrualAdjustmentStatus.COMPLETED || next == AccrualAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AccrualAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AccrualAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual adjustment", code);
    }

    public double adjustedValue() {
        return Math.round((double) windowDays * approvalLimit * 100.0) / 100.0;
    }

    public AccrualAdjustment copy() {
        return new AccrualAdjustment(
                code,
                name,
                maximum,
                archived,
                glAccount,
                valueDate,
                visible,
                approvalLimit,
                rate,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
