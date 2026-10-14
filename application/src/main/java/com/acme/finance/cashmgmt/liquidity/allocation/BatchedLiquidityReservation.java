package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;

/** A batched liquidity reservation as the liquidity team keeps it. */
public final class BatchedLiquidityReservation {
    private final String code;
    private final String title;
    private final double weight;
    private final String segment;
    private final String name;
    private final String notes;
    private final String summary;
    private final boolean archived;
    private final double approvalLimit;
    private BatchedLiquidityReservationStatus status;

    public BatchedLiquidityReservation(
            String code,
            String title,
            double weight,
            String segment,
            String name,
            String notes,
            String summary,
            boolean archived,
            double approvalLimit,
            BatchedLiquidityReservationStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.segment = segment;
        this.name = name;
        this.notes = notes;
        this.summary = summary;
        this.archived = archived;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public BatchedLiquidityReservationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLiquidityReservationStatus status) {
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

    public boolean canMoveTo(BatchedLiquidityReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == BatchedLiquidityReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedLiquidityReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched liquidity reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round((approvalLimit + weight) * 100.0) / 100.0;
    }

    public BatchedLiquidityReservation copy() {
        return new BatchedLiquidityReservation(
                code,
                title,
                weight,
                segment,
                name,
                notes,
                summary,
                archived,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
