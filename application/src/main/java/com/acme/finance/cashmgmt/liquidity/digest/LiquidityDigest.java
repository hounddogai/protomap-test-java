package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;

/** A liquidity digest. Its code is unique within a tenant. */
public final class LiquidityDigest {
    private String code;
    private String label;
    private final String checksum;
    private final int valueDate;
    private int endsAt;
    private final String region;
    private final String description;
    private final double floorValue;
    private int limit;
    private final String fiscalPeriod;
    private LiquidityDigestStatus status;

    public LiquidityDigest(
            String code,
            String label,
            String checksum,
            int valueDate,
            int endsAt,
            String region,
            String description,
            double floorValue,
            int limit,
            String fiscalPeriod,
            LiquidityDigestStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.valueDate = valueDate;
        this.endsAt = endsAt;
        this.region = region;
        this.description = description;
        this.floorValue = floorValue;
        this.limit = limit;
        this.fiscalPeriod = fiscalPeriod;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getRegion() {
        return region;
    }

    public String getDescription() {
        return description;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public LiquidityDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityDigestStatus status) {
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

    public boolean canMoveTo(LiquidityDigestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LiquidityDigestStatus.VALIDATED || next == LiquidityDigestStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == LiquidityDigestStatus.PUBLISHED || next == LiquidityDigestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LiquidityDigestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "liquidity digest", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt + (double) limit) * 100.0) / 100.0;
    }

    public LiquidityDigest copy() {
        return new LiquidityDigest(
                code,
                label,
                checksum,
                valueDate,
                endsAt,
                region,
                description,
                floorValue,
                limit,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
