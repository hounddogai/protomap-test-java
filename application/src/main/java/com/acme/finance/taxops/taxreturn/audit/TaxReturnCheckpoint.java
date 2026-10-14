package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;

/** A tax return checkpoint. Its code is unique within a tenant. */
public final class TaxReturnCheckpoint {
    private String code;
    private String name;
    private double discount;
    private int revision;
    private final int durationMinutes;
    private final String checksum;
    private final String segment;
    private double floorValue;
    private TaxReturnCheckpointStatus status;

    public TaxReturnCheckpoint(
            String code,
            String name,
            double discount,
            int revision,
            int durationMinutes,
            String checksum,
            String segment,
            double floorValue,
            TaxReturnCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.checksum = checksum;
        this.segment = segment;
        this.floorValue = floorValue;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getSegment() {
        return segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public TaxReturnCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnCheckpointStatus status) {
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

    public boolean canMoveTo(TaxReturnCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TaxReturnCheckpointStatus.DONE || next == TaxReturnCheckpointStatus.FAILED;
            }
            case DONE -> {
                return next == TaxReturnCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tax return checkpoint", code);
    }

    public double weightedExposure() {
        return Math.round((discount + floorValue) * 100.0) / 100.0;
    }

    public TaxReturnCheckpoint copy() {
        return new TaxReturnCheckpoint(
                code,
                name,
                discount,
                revision,
                durationMinutes,
                checksum,
                segment,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
