package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.kit.text.Text;

/** One accrual draft, with what the planners need to act on it. */
public final class AccrualDraft {
    private String code;
    private final String title;
    private final String phone;
    private final String entityCode;
    private final String reviewer;
    private final double floorValue;
    private final double taxRate;
    private int retries;
    private AccrualDraftStatus status;

    public AccrualDraft(
            String code,
            String title,
            String phone,
            String entityCode,
            String reviewer,
            double floorValue,
            double taxRate,
            int retries,
            AccrualDraftStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.floorValue = floorValue;
        this.taxRate = taxRate;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public AccrualDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualDraftStatus status) {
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

    public boolean canMoveTo(AccrualDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AccrualDraftStatus.SUSPENDED || next == AccrualDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AccrualDraftStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == AccrualDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AccrualDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) retries + taxRate) * 100.0) / 100.0;
    }

    public AccrualDraft copy() {
        return new AccrualDraft(code, title, phone, entityCode, reviewer, floorValue, taxRate, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
