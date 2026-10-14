package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.text.Text;

/** A commitment snapshot as the commitment team keeps it. */
public final class CommitmentSnapshot {
    private final String code;
    private String title;
    private int expiresAt;
    private final int createdAt;
    private final double amount;
    private double weight;
    private String category;
    private final double interestRate;
    private final int sequence;
    private final boolean approved;
    private final int tenorDays;
    private CommitmentSnapshotStatus status;

    public CommitmentSnapshot(
            String code,
            String title,
            int expiresAt,
            int createdAt,
            double amount,
            double weight,
            String category,
            double interestRate,
            int sequence,
            boolean approved,
            int tenorDays,
            CommitmentSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.amount = amount;
        this.weight = weight;
        this.category = category;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.approved = approved;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public CommitmentSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentSnapshotStatus status) {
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

    public boolean canMoveTo(CommitmentSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) expiresAt + amount) * 100.0) / 100.0;
    }

    public CommitmentSnapshot copy() {
        return new CommitmentSnapshot(
                code,
                title,
                expiresAt,
                createdAt,
                amount,
                weight,
                category,
                interestRate,
                sequence,
                approved,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
