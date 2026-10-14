package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.text.Text;

/** The record of a primary receipt score and its current status. */
public final class PrimaryReceiptScore {
    private final String code;
    private final String label;
    private int createdAt;
    private final String description;
    private final int endsAt;
    private final double weight;
    private final int sequence;
    private final double taxRate;
    private PrimaryReceiptScoreStatus status;

    public PrimaryReceiptScore(
            String code,
            String label,
            int createdAt,
            String description,
            int endsAt,
            double weight,
            int sequence,
            double taxRate,
            PrimaryReceiptScoreStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.description = description;
        this.endsAt = endsAt;
        this.weight = weight;
        this.sequence = sequence;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public int getSequence() {
        return sequence;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PrimaryReceiptScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryReceiptScoreStatus status) {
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

    public boolean canMoveTo(PrimaryReceiptScoreStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryReceiptScoreStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PrimaryReceiptScoreStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryReceiptScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary receipt score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) createdAt - weight) * 100.0) / 100.0;
    }

    public PrimaryReceiptScore copy() {
        return new PrimaryReceiptScore(code, label, createdAt, description, endsAt, weight, sequence, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
