package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;

/** One tiered approval chain review, with what the planners need to act on it. */
public final class TieredApprovalChainReview {
    private String code;
    private String label;
    private double amount;
    private int endsAt;
    private final double cost;
    private double weight;
    private final String entityCode;
    private final int sequence;
    private final String country;
    private final int tenorDays;
    private final String invoiceRef;
    private TieredApprovalChainReviewStatus status;

    public TieredApprovalChainReview(
            String code,
            String label,
            double amount,
            int endsAt,
            double cost,
            double weight,
            String entityCode,
            int sequence,
            String country,
            int tenorDays,
            String invoiceRef,
            TieredApprovalChainReviewStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.endsAt = endsAt;
        this.cost = cost;
        this.weight = weight;
        this.entityCode = entityCode;
        this.sequence = sequence;
        this.country = country;
        this.tenorDays = tenorDays;
        this.invoiceRef = invoiceRef;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCost() {
        return cost;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public TieredApprovalChainReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TieredApprovalChainReviewStatus status) {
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

    public boolean canMoveTo(TieredApprovalChainReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredApprovalChainReviewStatus.DONE;
            }
            case QUEUED -> {
                return next == TieredApprovalChainReviewStatus.RUNNING || next == TieredApprovalChainReviewStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredApprovalChainReviewStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredApprovalChainReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered approval chain review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered approval chain review", code);
    }

    public double projectedValue() {
        return Math.round((double) tenorDays * weight * 100.0) / 100.0;
    }

    public TieredApprovalChainReview copy() {
        return new TieredApprovalChainReview(
                code,
                label,
                amount,
                endsAt,
                cost,
                weight,
                entityCode,
                sequence,
                country,
                tenorDays,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
