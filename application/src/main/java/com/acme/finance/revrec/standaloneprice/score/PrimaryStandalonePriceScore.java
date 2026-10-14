package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;

/** The record of a primary standalone price score and its current status. */
public final class PrimaryStandalonePriceScore {
    private final String code;
    private final String label;
    private final String description;
    private final int attempts;
    private final boolean archived;
    private int quantity;
    private int createdAt;
    private final double score;
    private PrimaryStandalonePriceScoreStatus status;

    public PrimaryStandalonePriceScore(
            String code,
            String label,
            String description,
            int attempts,
            boolean archived,
            int quantity,
            int createdAt,
            double score,
            PrimaryStandalonePriceScoreStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.attempts = attempts;
        this.archived = archived;
        this.quantity = quantity;
        this.createdAt = createdAt;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public PrimaryStandalonePriceScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStandalonePriceScoreStatus status) {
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

    public boolean canMoveTo(PrimaryStandalonePriceScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PrimaryStandalonePriceScoreStatus.RUNNING || next == PrimaryStandalonePriceScoreStatus.DONE;
            }
            case RUNNING -> {
                return next == PrimaryStandalonePriceScoreStatus.DONE;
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

    public void moveTo(PrimaryStandalonePriceScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary standalone price score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) attempts + score) * 100.0) / 100.0;
    }

    public PrimaryStandalonePriceScore copy() {
        return new PrimaryStandalonePriceScore(
                code,
                label,
                description,
                attempts,
                archived,
                quantity,
                createdAt,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
