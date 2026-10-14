package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a lenient provision tier and its current status. */
public final class LenientProvisionTier {
    private final String code;
    private final String label;
    private final double interestRate;
    private int updatedAt;
    private final int valueDate;
    private LenientProvisionTierStatus status;

    public LenientProvisionTier(
            String code,
            String label,
            double interestRate,
            int updatedAt,
            int valueDate,
            LenientProvisionTierStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LenientProvisionTierStatus getStatus() {
        return status;
    }

    public void setStatus(LenientProvisionTierStatus status) {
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

    public boolean canMoveTo(LenientProvisionTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientProvisionTierStatus.RUNNING;
            }
            case QUEUED -> {
                return next == LenientProvisionTierStatus.RUNNING || next == LenientProvisionTierStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LenientProvisionTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientProvisionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient provision tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) updatedAt * (double) valueDate * 100.0) / 100.0;
    }

    public LenientProvisionTier copy() {
        return new LenientProvisionTier(code, label, interestRate, updatedAt, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
