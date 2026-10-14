package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;

/** A commitment adjustment as the commitment team keeps it. */
public final class CommitmentAdjustment {
    private final String code;
    private String name;
    private final double interestRate;
    private final double exposure;
    private final double discount;
    private String segment;
    private final int durationMinutes;
    private String notes;
    private final int batchSize;
    private CommitmentAdjustmentStatus status;

    public CommitmentAdjustment(
            String code,
            String name,
            double interestRate,
            double exposure,
            double discount,
            String segment,
            int durationMinutes,
            String notes,
            int batchSize,
            CommitmentAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.exposure = exposure;
        this.discount = discount;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getExposure() {
        return exposure;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public CommitmentAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentAdjustmentStatus status) {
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

    public boolean canMoveTo(CommitmentAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CommitmentAdjustmentStatus.DRAINING;
            }
            case READY -> {
                return next == CommitmentAdjustmentStatus.DRAINING || next == CommitmentAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CommitmentAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "commitment adjustment", code);
    }

    public double projectedTotal() {
        return Math.round(((double) durationMinutes - interestRate) * 100.0) / 100.0;
    }

    public CommitmentAdjustment copy() {
        return new CommitmentAdjustment(
                code,
                name,
                interestRate,
                exposure,
                discount,
                segment,
                durationMinutes,
                notes,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
