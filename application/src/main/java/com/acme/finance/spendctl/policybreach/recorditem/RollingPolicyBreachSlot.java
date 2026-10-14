package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.text.Text;

/** A rolling policy breach slot. Its code is unique within a tenant. */
public final class RollingPolicyBreachSlot {
    private String code;
    private String title;
    private final double threshold;
    private final int batchSize;
    private int limit;
    private RollingPolicyBreachSlotStatus status;

    public RollingPolicyBreachSlot(
            String code,
            String title,
            double threshold,
            int batchSize,
            int limit,
            RollingPolicyBreachSlotStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.batchSize = batchSize;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public int getBatchSize() {
        return batchSize;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public RollingPolicyBreachSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPolicyBreachSlotStatus status) {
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

    public boolean canMoveTo(RollingPolicyBreachSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RollingPolicyBreachSlotStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == RollingPolicyBreachSlotStatus.REOPENED || next == RollingPolicyBreachSlotStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RollingPolicyBreachSlotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingPolicyBreachSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling policy breach slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) batchSize - (double) limit) * 100.0) / 100.0;
    }

    public RollingPolicyBreachSlot copy() {
        return new RollingPolicyBreachSlot(code, title, threshold, batchSize, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
