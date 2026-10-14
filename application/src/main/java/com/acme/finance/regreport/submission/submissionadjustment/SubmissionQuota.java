package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;

/** The record of a submission quota and its current status. */
public final class SubmissionQuota {
    private String code;
    private String label;
    private int limit;
    private final double taxRate;
    private final boolean pinned;
    private final int graceDays;
    private final double discount;
    private int updatedAt;
    private final int quantity;
    private SubmissionQuotaStatus status;

    public SubmissionQuota(
            String code,
            String label,
            int limit,
            double taxRate,
            boolean pinned,
            int graceDays,
            double discount,
            int updatedAt,
            int quantity,
            SubmissionQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.taxRate = taxRate;
        this.pinned = pinned;
        this.graceDays = graceDays;
        this.discount = discount;
        this.updatedAt = updatedAt;
        this.quantity = quantity;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public SubmissionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == SubmissionQuotaStatus.SUSPENDED || next == SubmissionQuotaStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == SubmissionQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) quantity + (double) updatedAt) * 100.0) / 100.0;
    }

    public SubmissionQuota copy() {
        return new SubmissionQuota(
                code,
                label,
                limit,
                taxRate,
                pinned,
                graceDays,
                discount,
                updatedAt,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
