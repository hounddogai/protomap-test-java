package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;

/** A scheduled purchase card checkpoint as the purchase card team keeps it. */
public final class ScheduledPurchaseCardCheckpoint {
    private String code;
    private final String label;
    private final double cost;
    private final String entityCode;
    private double interestRate;
    private final String costCenter;
    private final int bookingDate;
    private final boolean archived;
    private final int sequence;
    private final String category;
    private ScheduledPurchaseCardCheckpointStatus status;

    public ScheduledPurchaseCardCheckpoint(
            String code,
            String label,
            double cost,
            String entityCode,
            double interestRate,
            String costCenter,
            int bookingDate,
            boolean archived,
            int sequence,
            String category,
            ScheduledPurchaseCardCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.entityCode = entityCode;
        this.interestRate = interestRate;
        this.costCenter = costCenter;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.sequence = sequence;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCategory() {
        return category;
    }

    public ScheduledPurchaseCardCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPurchaseCardCheckpointStatus status) {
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

    public boolean canMoveTo(ScheduledPurchaseCardCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledPurchaseCardCheckpointStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledPurchaseCardCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled purchase card checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(interestRate * cost * 100.0) / 100.0;
    }

    public ScheduledPurchaseCardCheckpoint copy() {
        return new ScheduledPurchaseCardCheckpoint(
                code,
                label,
                cost,
                entityCode,
                interestRate,
                costCenter,
                bookingDate,
                archived,
                sequence,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
