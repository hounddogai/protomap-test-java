package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card policy and its current status. */
public final class PurchaseCardPolicy {
    private final String code;
    private final String title;
    private final String category;
    private final int batchSize;
    private final double budget;
    private final int sequence;
    private PurchaseCardPolicyStatus status;

    public PurchaseCardPolicy(
            String code,
            String title,
            String category,
            int batchSize,
            double budget,
            int sequence,
            PurchaseCardPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.batchSize = batchSize;
        this.budget = budget;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getBudget() {
        return budget;
    }

    public int getSequence() {
        return sequence;
    }

    public PurchaseCardPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PurchaseCardPolicyStatus.REVOKED || next == PurchaseCardPolicyStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PurchaseCardPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((budget + (double) batchSize) * 100.0) / 100.0;
    }

    public PurchaseCardPolicy copy() {
        return new PurchaseCardPolicy(code, title, category, batchSize, budget, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
