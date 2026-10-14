package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;

/** One driver mapping, with what the planners need to act on it. */
public final class DriverMapping {
    private String code;
    private final String title;
    private final String entityCode;
    private String externalRef;
    private int createdAt;
    private final int updatedAt;
    private double cost;
    private final double floorValue;
    private DriverMappingStatus status;

    public DriverMapping(
            String code,
            String title,
            String entityCode,
            String externalRef,
            int createdAt,
            int updatedAt,
            double cost,
            double floorValue,
            DriverMappingStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.externalRef = externalRef;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.cost = cost;
        this.floorValue = floorValue;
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

    public String getEntityCode() {
        return entityCode;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DriverMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DriverMappingStatus status) {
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

    public boolean canMoveTo(DriverMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DriverMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DriverMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) createdAt * cost * 100.0) / 100.0;
    }

    public DriverMapping copy() {
        return new DriverMapping(code, title, entityCode, externalRef, createdAt, updatedAt, cost, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
