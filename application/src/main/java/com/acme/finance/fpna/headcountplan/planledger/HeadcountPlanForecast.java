package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;

/** A headcount plan forecast. Its code is unique within a tenant. */
public final class HeadcountPlanForecast {
    private String code;
    private final String name;
    private final double floorValue;
    private final String checksum;
    private final double amount;
    private String region;
    private int createdAt;
    private final double ceiling;
    private final int expiresAt;
    private int version;
    private HeadcountPlanForecastStatus status;

    public HeadcountPlanForecast(
            String code,
            String name,
            double floorValue,
            String checksum,
            double amount,
            String region,
            int createdAt,
            double ceiling,
            int expiresAt,
            int version,
            HeadcountPlanForecastStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.amount = amount;
        this.region = region;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.expiresAt = expiresAt;
        this.version = version;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public HeadcountPlanForecastStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == HeadcountPlanForecastStatus.IN_PROGRESS || next == HeadcountPlanForecastStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == HeadcountPlanForecastStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == HeadcountPlanForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "headcount plan forecast", code);
    }

    public double weightedExposure() {
        return Math.round(amount * (double) createdAt * 100.0) / 100.0;
    }

    public HeadcountPlanForecast copy() {
        return new HeadcountPlanForecast(
                code,
                name,
                floorValue,
                checksum,
                amount,
                region,
                createdAt,
                ceiling,
                expiresAt,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
