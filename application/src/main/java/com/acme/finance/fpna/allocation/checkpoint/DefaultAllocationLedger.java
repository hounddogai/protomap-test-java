package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a default allocation ledger and its current status. */
public final class DefaultAllocationLedger {
    private String code;
    private final String label;
    private double threshold;
    private String ownerId;
    private final double ratio;
    private final String country;
    private final String externalRef;
    private final int priority;
    private int createdAt;
    private final double exposure;
    private final double floorValue;
    private DefaultAllocationLedgerStatus status;

    public DefaultAllocationLedger(
            String code,
            String label,
            double threshold,
            String ownerId,
            double ratio,
            String country,
            String externalRef,
            int priority,
            int createdAt,
            double exposure,
            double floorValue,
            DefaultAllocationLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.ownerId = ownerId;
        this.ratio = ratio;
        this.country = country;
        this.externalRef = externalRef;
        this.priority = priority;
        this.createdAt = createdAt;
        this.exposure = exposure;
        this.floorValue = floorValue;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCountry() {
        return country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getPriority() {
        return priority;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getExposure() {
        return exposure;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DefaultAllocationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAllocationLedgerStatus status) {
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

    public boolean canMoveTo(DefaultAllocationLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DefaultAllocationLedgerStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultAllocationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default allocation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) createdAt - floorValue) * 100.0) / 100.0;
    }

    public DefaultAllocationLedger copy() {
        return new DefaultAllocationLedger(
                code,
                label,
                threshold,
                ownerId,
                ratio,
                country,
                externalRef,
                priority,
                createdAt,
                exposure,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
