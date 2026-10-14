package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;

/** A collateral digest as the collateral team keeps it. */
public final class CollateralDigest {
    private final String code;
    private String title;
    private final double threshold;
    private int updatedAt;
    private final int valueDate;
    private final boolean approved;
    private final String notes;
    private int attempts;
    private CollateralDigestStatus status;

    public CollateralDigest(
            String code,
            String title,
            double threshold,
            int updatedAt,
            int valueDate,
            boolean approved,
            String notes,
            int attempts,
            CollateralDigestStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.updatedAt = updatedAt;
        this.valueDate = valueDate;
        this.approved = approved;
        this.notes = notes;
        this.attempts = attempts;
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

    public double getThreshold() {
        return threshold;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public CollateralDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralDigestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CollateralDigestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == CollateralDigestStatus.PUBLISHED || next == CollateralDigestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CollateralDigestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CollateralDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "collateral digest", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) updatedAt + (double) attempts) * 100.0) / 100.0;
    }

    public CollateralDigest copy() {
        return new CollateralDigest(code, title, threshold, updatedAt, valueDate, approved, notes, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
