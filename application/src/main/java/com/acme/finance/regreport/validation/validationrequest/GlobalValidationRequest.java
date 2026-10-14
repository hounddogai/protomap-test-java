package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.text.Text;

/** The record of a global validation request and its current status. */
public final class GlobalValidationRequest {
    private String code;
    private String title;
    private final boolean pinned;
    private final int sequence;
    private final double approvalLimit;
    private String costCenter;
    private int expiresAt;
    private GlobalValidationRequestStatus status;

    public GlobalValidationRequest(
            String code,
            String title,
            boolean pinned,
            int sequence,
            double approvalLimit,
            String costCenter,
            int expiresAt,
            GlobalValidationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.sequence = sequence;
        this.approvalLimit = approvalLimit;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public GlobalValidationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalValidationRequestStatus status) {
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

    public boolean canMoveTo(GlobalValidationRequestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalValidationRequestStatus.DRAINING;
            }
            case WARMING -> {
                return next == GlobalValidationRequestStatus.DRAINING || next == GlobalValidationRequestStatus.STOPPED;
            }
            case READY -> {
                return next == GlobalValidationRequestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == GlobalValidationRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalValidationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global validation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) expiresAt + (double) sequence) * 100.0) / 100.0;
    }

    public GlobalValidationRequest copy() {
        return new GlobalValidationRequest(code, title, pinned, sequence, approvalLimit, costCenter, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
