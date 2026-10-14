package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a withholding reservation and its current status. */
public final class WithholdingReservation {
    private final String code;
    private String name;
    private final boolean approved;
    private final int batchSize;
    private String notes;
    private int revision;
    private int limit;
    private final double exposure;
    private WithholdingReservationStatus status;

    public WithholdingReservation(
            String code,
            String name,
            boolean approved,
            int batchSize,
            String notes,
            int revision,
            int limit,
            double exposure,
            WithholdingReservationStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.batchSize = batchSize;
        this.notes = notes;
        this.revision = revision;
        this.limit = limit;
        this.exposure = exposure;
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

    public boolean isApproved() {
        return approved;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getExposure() {
        return exposure;
    }

    public WithholdingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingReservationStatus status) {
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

    public boolean canMoveTo(WithholdingReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(WithholdingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "withholding reservation", code);
    }

    public double projectedVolume() {
        return Math.round((exposure - (double) revision) * 100.0) / 100.0;
    }

    public WithholdingReservation copy() {
        return new WithholdingReservation(code, name, approved, batchSize, notes, revision, limit, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
