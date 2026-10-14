package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;

/** One accrual snapshot, with what the planners need to act on it. */
public final class AccrualSnapshot {
    private final String code;
    private String label;
    private final double taxRate;
    private int sequence;
    private final double floorValue;
    private int updatedAt;
    private final String phone;
    private final String country;
    private AccrualSnapshotStatus status;

    public AccrualSnapshot(
            String code,
            String label,
            double taxRate,
            int sequence,
            double floorValue,
            int updatedAt,
            String phone,
            String country,
            AccrualSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.sequence = sequence;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.phone = phone;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getCountry() {
        return country;
    }

    public AccrualSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AccrualSnapshotStatus.PUBLISHED || next == AccrualSnapshotStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round((floorValue - (double) updatedAt) * 100.0) / 100.0;
    }

    public AccrualSnapshot copy() {
        return new AccrualSnapshot(code, label, taxRate, sequence, floorValue, updatedAt, phone, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
