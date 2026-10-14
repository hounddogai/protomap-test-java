package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;

/** A approval chain request as the approval chain team keeps it. */
public final class ApprovalChainRequest {
    private final String code;
    private String title;
    private String ownerId;
    private double maximum;
    private double margin;
    private ApprovalChainRequestStatus status;

    public ApprovalChainRequest(
            String code,
            String title,
            String ownerId,
            double maximum,
            double margin,
            ApprovalChainRequestStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.maximum = maximum;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ApprovalChainRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainRequestStatus status) {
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

    public boolean canMoveTo(ApprovalChainRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ApprovalChainRequestStatus.SCHEDULED || next == ApprovalChainRequestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == ApprovalChainRequestStatus.COMPLETED || next == ApprovalChainRequestStatus.CANCELLED;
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
                return next == ApprovalChainRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((maximum + margin) * 100.0) / 100.0;
    }

    public ApprovalChainRequest copy() {
        return new ApprovalChainRequest(code, title, ownerId, maximum, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
