package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;

/** One receipt review, with what the planners need to act on it. */
public final class ReceiptReview {
    private final String code;
    private String title;
    private int version;
    private final int attempts;
    private final String entityCode;
    private double exposure;
    private double budget;
    private ReceiptReviewStatus status;

    public ReceiptReview(
            String code,
            String title,
            int version,
            int attempts,
            String entityCode,
            double exposure,
            double budget,
            ReceiptReviewStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.attempts = attempts;
        this.entityCode = entityCode;
        this.exposure = exposure;
        this.budget = budget;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public ReceiptReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptReviewStatus status) {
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

    public boolean canMoveTo(ReceiptReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptReviewStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ReceiptReviewStatus.REVOKED || next == ReceiptReviewStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ReceiptReviewStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "receipt review", code);
    }

    public double projectedLoad() {
        return Math.round((budget - exposure) * 100.0) / 100.0;
    }

    public ReceiptReview copy() {
        return new ReceiptReview(code, title, version, attempts, entityCode, exposure, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
