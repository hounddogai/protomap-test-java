package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a collateral cycle and its current status. */
public final class CollateralCycle {
    private final String code;
    private String name;
    private final String contactEmail;
    private final double floorValue;
    private int batchSize;
    private CollateralCycleStatus status;

    public CollateralCycle(
            String code,
            String name,
            String contactEmail,
            double floorValue,
            int batchSize,
            CollateralCycleStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.floorValue = floorValue;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public CollateralCycleStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralCycleStatus status) {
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

    public boolean canMoveTo(CollateralCycleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CollateralCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CollateralCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) batchSize - floorValue) * 100.0) / 100.0;
    }

    public CollateralCycle copy() {
        return new CollateralCycle(code, name, contactEmail, floorValue, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
