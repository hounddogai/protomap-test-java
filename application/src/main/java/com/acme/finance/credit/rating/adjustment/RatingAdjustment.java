package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a rating adjustment and its current status. */
public final class RatingAdjustment {
    private final String code;
    private final String name;
    private String description;
    private final double rate;
    private final int retries;
    private double score;
    private int createdAt;
    private String ledgerCode;
    private final String notes;
    private RatingAdjustmentStatus status;

    public RatingAdjustment(
            String code,
            String name,
            String description,
            double rate,
            int retries,
            double score,
            int createdAt,
            String ledgerCode,
            String notes,
            RatingAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.rate = rate;
        this.retries = retries;
        this.score = score;
        this.createdAt = createdAt;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getRate() {
        return rate;
    }

    public int getRetries() {
        return retries;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public RatingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RatingAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RatingAdjustmentStatus.REJECTED || next == RatingAdjustmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RatingAdjustmentStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(score * (double) retries * 100.0) / 100.0;
    }

    public RatingAdjustment copy() {
        return new RatingAdjustment(
                code,
                name,
                description,
                rate,
                retries,
                score,
                createdAt,
                ledgerCode,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
