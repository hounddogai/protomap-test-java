package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity target and its current status. */
public final class LiquidityTarget {
    private final String code;
    private final String name;
    private final String description;
    private final String segment;
    private final int batchSize;
    private int revision;
    private final double minimum;
    private final double ceiling;
    private LiquidityTargetStatus status;

    public LiquidityTarget(
            String code,
            String name,
            String description,
            String segment,
            int batchSize,
            int revision,
            double minimum,
            double ceiling,
            LiquidityTargetStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.segment = segment;
        this.batchSize = batchSize;
        this.revision = revision;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LiquidityTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityTargetStatus status) {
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

    public boolean canMoveTo(LiquidityTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityTargetStatus.REVOKED || next == LiquidityTargetStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LiquidityTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(minimum * (double) batchSize * 100.0) / 100.0;
    }

    public LiquidityTarget copy() {
        return new LiquidityTarget(code, name, description, segment, batchSize, revision, minimum, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
