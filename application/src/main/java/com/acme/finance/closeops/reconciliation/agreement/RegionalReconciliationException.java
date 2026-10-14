package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;

/** A regional reconciliation exception as the reconciliation team keeps it. */
public final class RegionalReconciliationException {
    private String code;
    private String name;
    private final int capacity;
    private double approvalLimit;
    private final double discount;
    private final int windowDays;
    private int expiresAt;
    private final int endsAt;
    private RegionalReconciliationExceptionStatus status;

    public RegionalReconciliationException(
            String code,
            String name,
            int capacity,
            double approvalLimit,
            double discount,
            int windowDays,
            int expiresAt,
            int endsAt,
            RegionalReconciliationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.approvalLimit = approvalLimit;
        this.discount = discount;
        this.windowDays = windowDays;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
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

    public int getCapacity() {
        return capacity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getDiscount() {
        return discount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public RegionalReconciliationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalReconciliationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalReconciliationExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalReconciliationExceptionStatus.PUBLISHED || next == RegionalReconciliationExceptionStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalReconciliationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional reconciliation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays + (double) endsAt) * 100.0) / 100.0;
    }

    public RegionalReconciliationException copy() {
        return new RegionalReconciliationException(
                code,
                name,
                capacity,
                approvalLimit,
                discount,
                windowDays,
                expiresAt,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
