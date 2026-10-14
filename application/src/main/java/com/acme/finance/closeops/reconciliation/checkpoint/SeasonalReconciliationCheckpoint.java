package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.text.Text;

/** A seasonal reconciliation checkpoint. Its code is unique within a tenant. */
public final class SeasonalReconciliationCheckpoint {
    private String code;
    private String name;
    private int bookingDate;
    private final String costCenter;
    private String segment;
    private final int tenorDays;
    private final String ownerId;
    private final double maximum;
    private final String country;
    private final int batchSize;
    private final String description;
    private SeasonalReconciliationCheckpointStatus status;

    public SeasonalReconciliationCheckpoint(
            String code,
            String name,
            int bookingDate,
            String costCenter,
            String segment,
            int tenorDays,
            String ownerId,
            double maximum,
            String country,
            int batchSize,
            String description,
            SeasonalReconciliationCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.costCenter = costCenter;
        this.segment = segment;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.maximum = maximum;
        this.country = country;
        this.batchSize = batchSize;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCountry() {
        return country;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getDescription() {
        return description;
    }

    public SeasonalReconciliationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalReconciliationCheckpointStatus status) {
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

    public boolean canMoveTo(SeasonalReconciliationCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalReconciliationCheckpointStatus.RESOLVED || next == SeasonalReconciliationCheckpointStatus.ARCHIVED;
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
                return next == SeasonalReconciliationCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalReconciliationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal reconciliation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal reconciliation checkpoint", code);
    }

    public double weightedTotal() {
        return Math.round(((double) tenorDays + (double) bookingDate) * 100.0) / 100.0;
    }

    public SeasonalReconciliationCheckpoint copy() {
        return new SeasonalReconciliationCheckpoint(
                code,
                name,
                bookingDate,
                costCenter,
                segment,
                tenorDays,
                ownerId,
                maximum,
                country,
                batchSize,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
