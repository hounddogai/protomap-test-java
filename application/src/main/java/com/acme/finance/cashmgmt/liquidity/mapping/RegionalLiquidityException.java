package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;

/** A regional liquidity exception. Its code is unique within a tenant. */
public final class RegionalLiquidityException {
    private final String code;
    private final String name;
    private final int batchSize;
    private final String reviewer;
    private int revision;
    private RegionalLiquidityExceptionStatus status;

    public RegionalLiquidityException(
            String code,
            String name,
            int batchSize,
            String reviewer,
            int revision,
            RegionalLiquidityExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.reviewer = reviewer;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public RegionalLiquidityExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLiquidityExceptionStatus status) {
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

    public boolean canMoveTo(RegionalLiquidityExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalLiquidityExceptionStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RegionalLiquidityExceptionStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RegionalLiquidityExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional liquidity exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) revision + (double) batchSize) * 100.0) / 100.0;
    }

    public RegionalLiquidityException copy() {
        return new RegionalLiquidityException(code, name, batchSize, reviewer, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
