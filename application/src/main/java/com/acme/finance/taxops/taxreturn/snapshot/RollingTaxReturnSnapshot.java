package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.text.Text;

/** A rolling tax return snapshot. Its code is unique within a tenant. */
public final class RollingTaxReturnSnapshot {
    private final String code;
    private final String label;
    private final int batchSize;
    private final String counterparty;
    private final double amount;
    private final String name;
    private int createdAt;
    private final String channel;
    private final double score;
    private RollingTaxReturnSnapshotStatus status;

    public RollingTaxReturnSnapshot(
            String code,
            String label,
            int batchSize,
            String counterparty,
            double amount,
            String name,
            int createdAt,
            String channel,
            double score,
            RollingTaxReturnSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.counterparty = counterparty;
        this.amount = amount;
        this.name = name;
        this.createdAt = createdAt;
        this.channel = channel;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public RollingTaxReturnSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RollingTaxReturnSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingTaxReturnSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingTaxReturnSnapshotStatus.RUNNING || next == RollingTaxReturnSnapshotStatus.FAILED;
            }
            case QUEUED -> {
                return next == RollingTaxReturnSnapshotStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingTaxReturnSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling tax return snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling tax return snapshot", code);
    }

    public double adjustedValue() {
        return Math.round(((double) batchSize - amount) * 100.0) / 100.0;
    }

    public RollingTaxReturnSnapshot copy() {
        return new RollingTaxReturnSnapshot(
                code,
                label,
                batchSize,
                counterparty,
                amount,
                name,
                createdAt,
                channel,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
