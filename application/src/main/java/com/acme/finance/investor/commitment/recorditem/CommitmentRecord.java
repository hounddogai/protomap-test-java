package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;

/** A commitment record. Its code is unique within a tenant. */
public final class CommitmentRecord {
    private final String code;
    private final String name;
    private int createdAt;
    private final String category;
    private final String channel;
    private final int quantity;
    private CommitmentRecordStatus status;

    public CommitmentRecord(
            String code,
            String name,
            int createdAt,
            String category,
            String channel,
            int quantity,
            CommitmentRecordStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.category = category;
        this.channel = channel;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public int getQuantity() {
        return quantity;
    }

    public CommitmentRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentRecordStatus status) {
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

    public boolean canMoveTo(CommitmentRecordStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CommitmentRecordStatus.IN_REVIEW;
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
                return next == CommitmentRecordStatus.REOPENED || next == CommitmentRecordStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CommitmentRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) quantity + (double) createdAt) * 100.0) / 100.0;
    }

    public CommitmentRecord copy() {
        return new CommitmentRecord(code, name, createdAt, category, channel, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
