package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;

/** A batched policy breach override as the policy breach team keeps it. */
public final class BatchedPolicyBreachOverride {
    private final String code;
    private final String title;
    private final double principal;
    private final double maximum;
    private final double discount;
    private int expiresAt;
    private final int endsAt;
    private final boolean pinned;
    private final String ownerId;
    private BatchedPolicyBreachOverrideStatus status;

    public BatchedPolicyBreachOverride(
            String code,
            String title,
            double principal,
            double maximum,
            double discount,
            int expiresAt,
            int endsAt,
            boolean pinned,
            String ownerId,
            BatchedPolicyBreachOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.maximum = maximum;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public BatchedPolicyBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPolicyBreachOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPolicyBreachOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedPolicyBreachOverrideStatus.DRAINING || next == BatchedPolicyBreachOverrideStatus.STOPPED;
            }
            case WARMING -> {
                return next == BatchedPolicyBreachOverrideStatus.READY || next == BatchedPolicyBreachOverrideStatus.DRAINING;
            }
            case READY -> {
                return next == BatchedPolicyBreachOverrideStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPolicyBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched policy breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched policy breach override", code);
    }

    public double projectedLoad() {
        return Math.round(discount * principal * 100.0) / 100.0;
    }

    public BatchedPolicyBreachOverride copy() {
        return new BatchedPolicyBreachOverride(
                code,
                title,
                principal,
                maximum,
                discount,
                expiresAt,
                endsAt,
                pinned,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
