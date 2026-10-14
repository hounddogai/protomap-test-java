package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;

/** A purchase card checkpoint. Its code is unique within a tenant. */
public final class PurchaseCardCheckpoint {
    private String code;
    private final String title;
    private double interestRate;
    private int attempts;
    private final int durationMinutes;
    private double principal;
    private int createdAt;
    private String reviewer;
    private final int sequence;
    private final int capacity;
    private final int valueDate;
    private PurchaseCardCheckpointStatus status;

    public PurchaseCardCheckpoint(
            String code,
            String title,
            double interestRate,
            int attempts,
            int durationMinutes,
            double principal,
            int createdAt,
            String reviewer,
            int sequence,
            int capacity,
            int valueDate,
            PurchaseCardCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.sequence = sequence;
        this.capacity = capacity;
        this.valueDate = valueDate;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getSequence() {
        return sequence;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PurchaseCardCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardCheckpointStatus status) {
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

    public boolean canMoveTo(PurchaseCardCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PurchaseCardCheckpointStatus.GRANTED;
            }
            case GRANTED -> {
                return next == PurchaseCardCheckpointStatus.REVOKED || next == PurchaseCardCheckpointStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PurchaseCardCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "purchase card checkpoint", code);
    }

    public double netValue() {
        return Math.round(((double) attempts - (double) sequence) * 100.0) / 100.0;
    }

    public PurchaseCardCheckpoint copy() {
        return new PurchaseCardCheckpoint(
                code,
                title,
                interestRate,
                attempts,
                durationMinutes,
                principal,
                createdAt,
                reviewer,
                sequence,
                capacity,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
