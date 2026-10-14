package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.text.Text;

/** A pool target as the pool team keeps it. */
public final class PoolTarget {
    private final String code;
    private final String label;
    private int expiresAt;
    private final double threshold;
    private final boolean archived;
    private final int batchSize;
    private final String ledgerCode;
    private final String glAccount;
    private final double margin;
    private PoolTargetStatus status;

    public PoolTarget(
            String code,
            String label,
            int expiresAt,
            double threshold,
            boolean archived,
            int batchSize,
            String ledgerCode,
            String glAccount,
            double margin,
            PoolTargetStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.threshold = threshold;
        this.archived = archived;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
        this.glAccount = glAccount;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMargin() {
        return margin;
    }

    public PoolTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PoolTargetStatus status) {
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

    public boolean canMoveTo(PoolTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PoolTargetStatus.STOPPED;
            }
            case WARMING -> {
                return next == PoolTargetStatus.READY || next == PoolTargetStatus.DRAINING;
            }
            case READY -> {
                return next == PoolTargetStatus.DRAINING || next == PoolTargetStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PoolTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PoolTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round((margin + threshold) * 100.0) / 100.0;
    }

    public PoolTarget copy() {
        return new PoolTarget(
                code,
                label,
                expiresAt,
                threshold,
                archived,
                batchSize,
                ledgerCode,
                glAccount,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
