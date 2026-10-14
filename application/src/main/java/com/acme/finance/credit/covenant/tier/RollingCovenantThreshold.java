package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;

/** The record of a rolling covenant threshold and its current status. */
public final class RollingCovenantThreshold {
    private final String code;
    private final String label;
    private final String title;
    private int expiresAt;
    private final int batchSize;
    private RollingCovenantThresholdStatus status;

    public RollingCovenantThreshold(
            String code,
            String label,
            String title,
            int expiresAt,
            int batchSize,
            RollingCovenantThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.expiresAt = expiresAt;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public RollingCovenantThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCovenantThresholdStatus status) {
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

    public boolean canMoveTo(RollingCovenantThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RollingCovenantThresholdStatus.REJECTED || next == RollingCovenantThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RollingCovenantThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingCovenantThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling covenant threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round(((double) batchSize + (double) expiresAt) * 100.0) / 100.0;
    }

    public RollingCovenantThreshold copy() {
        return new RollingCovenantThreshold(code, label, title, expiresAt, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
