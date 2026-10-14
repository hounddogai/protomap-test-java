package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;

/** The record of a primary deferral tier and its current status. */
public final class PrimaryDeferralTier {
    private String code;
    private final String label;
    private int createdAt;
    private final boolean visible;
    private final int batchSize;
    private final double ratio;
    private final double margin;
    private PrimaryDeferralTierStatus status;

    public PrimaryDeferralTier(
            String code,
            String label,
            int createdAt,
            boolean visible,
            int batchSize,
            double ratio,
            double margin,
            PrimaryDeferralTierStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.visible = visible;
        this.batchSize = batchSize;
        this.ratio = ratio;
        this.margin = margin;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMargin() {
        return margin;
    }

    public PrimaryDeferralTierStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDeferralTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryDeferralTierStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PrimaryDeferralTierStatus.SUSPENDED || next == PrimaryDeferralTierStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PrimaryDeferralTierStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDeferralTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary deferral tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) createdAt + ratio) * 100.0) / 100.0;
    }

    public PrimaryDeferralTier copy() {
        return new PrimaryDeferralTier(code, label, createdAt, visible, batchSize, ratio, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
