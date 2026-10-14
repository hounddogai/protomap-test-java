package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.text.Text;

/** A billing tier as the billing team keeps it. */
public final class BillingTier {
    private final String code;
    private final String title;
    private final double weight;
    private final String reviewer;
    private int endsAt;
    private final boolean pinned;
    private BillingTierStatus status;

    public BillingTier(
            String code,
            String title,
            double weight,
            String reviewer,
            int endsAt,
            boolean pinned,
            BillingTierStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.reviewer = reviewer;
        this.endsAt = endsAt;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public BillingTierStatus getStatus() {
        return status;
    }

    public void setStatus(BillingTierStatus status) {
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

    public boolean canMoveTo(BillingTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BillingTierStatus.RESOLVED || next == BillingTierStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == BillingTierStatus.RESOLVED || next == BillingTierStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == BillingTierStatus.REOPENED || next == BillingTierStatus.ARCHIVED;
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

    public void moveTo(BillingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((weight + (double) endsAt) * 100.0) / 100.0;
    }

    public BillingTier copy() {
        return new BillingTier(code, title, weight, reviewer, endsAt, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
