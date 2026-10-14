package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;

/** One billing proposal, with what the planners need to act on it. */
public final class BillingProposal {
    private final String code;
    private String title;
    private String reviewer;
    private final double discount;
    private String segment;
    private final double amount;
    private BillingProposalStatus status;

    public BillingProposal(
            String code,
            String title,
            String reviewer,
            double discount,
            String segment,
            double amount,
            BillingProposalStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.discount = discount;
        this.segment = segment;
        this.amount = amount;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getAmount() {
        return amount;
    }

    public BillingProposalStatus getStatus() {
        return status;
    }

    public void setStatus(BillingProposalStatus status) {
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

    public boolean canMoveTo(BillingProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BillingProposalStatus.SCHEDULED || next == BillingProposalStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == BillingProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BillingProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "billing proposal", code);
    }

    public double netTotal() {
        return Math.round((amount - discount) * 100.0) / 100.0;
    }

    public BillingProposal copy() {
        return new BillingProposal(code, title, reviewer, discount, segment, amount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
