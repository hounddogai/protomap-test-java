package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;

/** A approval chain summary. Its code is unique within a tenant. */
public final class ApprovalChainSummary {
    private String code;
    private final String label;
    private final String contactEmail;
    private String currency;
    private int updatedAt;
    private int quantity;
    private final String ownerId;
    private final int sequence;
    private ApprovalChainSummaryStatus status;

    public ApprovalChainSummary(
            String code,
            String label,
            String contactEmail,
            String currency,
            int updatedAt,
            int quantity,
            String ownerId,
            int sequence,
            ApprovalChainSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.currency = currency;
        this.updatedAt = updatedAt;
        this.quantity = quantity;
        this.ownerId = ownerId;
        this.sequence = sequence;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public ApprovalChainSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainSummaryStatus status) {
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

    public boolean canMoveTo(ApprovalChainSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ApprovalChainSummaryStatus.READY;
            }
            case WARMING -> {
                return next == ApprovalChainSummaryStatus.READY || next == ApprovalChainSummaryStatus.DRAINING;
            }
            case READY -> {
                return next == ApprovalChainSummaryStatus.DRAINING || next == ApprovalChainSummaryStatus.STOPPED;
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

    public void moveTo(ApprovalChainSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "approval chain summary", code);
    }

    public double weightedVolume() {
        return Math.round(((double) updatedAt + (double) sequence) * 100.0) / 100.0;
    }

    public ApprovalChainSummary copy() {
        return new ApprovalChainSummary(
                code,
                label,
                contactEmail,
                currency,
                updatedAt,
                quantity,
                ownerId,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
