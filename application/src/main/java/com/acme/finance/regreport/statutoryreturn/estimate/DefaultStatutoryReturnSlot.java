package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;

/** A default statutory return slot. Its code is unique within a tenant. */
public final class DefaultStatutoryReturnSlot {
    private String code;
    private final String label;
    private final double ceiling;
    private final int attempts;
    private int updatedAt;
    private double approvalLimit;
    private final double threshold;
    private final double discount;
    private final double interestRate;
    private DefaultStatutoryReturnSlotStatus status;

    public DefaultStatutoryReturnSlot(
            String code,
            String label,
            double ceiling,
            int attempts,
            int updatedAt,
            double approvalLimit,
            double threshold,
            double discount,
            double interestRate,
            DefaultStatutoryReturnSlotStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.approvalLimit = approvalLimit;
        this.threshold = threshold;
        this.discount = discount;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getDiscount() {
        return discount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public DefaultStatutoryReturnSlotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultStatutoryReturnSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultStatutoryReturnSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultStatutoryReturnSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default statutory return slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((double) attempts * approvalLimit * 100.0) / 100.0;
    }

    public DefaultStatutoryReturnSlot copy() {
        return new DefaultStatutoryReturnSlot(
                code,
                label,
                ceiling,
                attempts,
                updatedAt,
                approvalLimit,
                threshold,
                discount,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
