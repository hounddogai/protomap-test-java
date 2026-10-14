package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;

/** A capped provision exception. Its code is unique within a tenant. */
public final class CappedProvisionException {
    private String code;
    private String title;
    private final double score;
    private final String segment;
    private final boolean archived;
    private final double rate;
    private final double approvalLimit;
    private final int quantity;
    private final double budget;
    private final double discount;
    private CappedProvisionExceptionStatus status;

    public CappedProvisionException(
            String code,
            String title,
            double score,
            String segment,
            boolean archived,
            double rate,
            double approvalLimit,
            int quantity,
            double budget,
            double discount,
            CappedProvisionExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.segment = segment;
        this.archived = archived;
        this.rate = rate;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.budget = budget;
        this.discount = discount;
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

    public double getScore() {
        return score;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public double getDiscount() {
        return discount;
    }

    public CappedProvisionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CappedProvisionExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedProvisionExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedProvisionExceptionStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedProvisionExceptionStatus.REOPENED;
            }
            case REOPENED -> {
                return next == CappedProvisionExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedProvisionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped provision exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((rate + discount) * 100.0) / 100.0;
    }

    public CappedProvisionException copy() {
        return new CappedProvisionException(
                code,
                title,
                score,
                segment,
                archived,
                rate,
                approvalLimit,
                quantity,
                budget,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
