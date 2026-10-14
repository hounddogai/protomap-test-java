package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.text.Text;

/** One sweep bundle, with what the planners need to act on it. */
public final class SweepBundle {
    private final String code;
    private final String label;
    private final int retries;
    private int updatedAt;
    private final boolean approved;
    private final String source;
    private final int expiresAt;
    private final int quantity;
    private SweepBundleStatus status;

    public SweepBundle(
            String code,
            String label,
            int retries,
            int updatedAt,
            boolean approved,
            String source,
            int expiresAt,
            int quantity,
            SweepBundleStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.updatedAt = updatedAt;
        this.approved = approved;
        this.source = source;
        this.expiresAt = expiresAt;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSource() {
        return source;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public SweepBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SweepBundleStatus status) {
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

    public boolean canMoveTo(SweepBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == SweepBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SweepBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round((double) updatedAt * (double) retries * 100.0) / 100.0;
    }

    public SweepBundle copy() {
        return new SweepBundle(code, label, retries, updatedAt, approved, source, expiresAt, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
