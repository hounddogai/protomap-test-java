package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.text.Text;

/** One reconciliation profile, with what the planners need to act on it. */
public final class ReconciliationProfile {
    private final String code;
    private final String label;
    private String phone;
    private final double approvalLimit;
    private int createdAt;
    private String reviewer;
    private ReconciliationProfileStatus status;

    public ReconciliationProfile(
            String code,
            String label,
            String phone,
            double approvalLimit,
            int createdAt,
            String reviewer,
            ReconciliationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public ReconciliationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationProfileStatus status) {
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

    public boolean canMoveTo(ReconciliationProfileStatus next) {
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
                return next == ReconciliationProfileStatus.ACTIVE || next == ReconciliationProfileStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReconciliationProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(approvalLimit * (double) createdAt * 100.0) / 100.0;
    }

    public ReconciliationProfile copy() {
        return new ReconciliationProfile(code, label, phone, approvalLimit, createdAt, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
