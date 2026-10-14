package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.text.Text;

/** One regional spend limit manifest, with what the planners need to act on it. */
public final class RegionalSpendLimitManifest {
    private String code;
    private String name;
    private double floorValue;
    private double rate;
    private final String region;
    private double ratio;
    private final int limit;
    private RegionalSpendLimitManifestStatus status;

    public RegionalSpendLimitManifest(
            String code,
            String name,
            double floorValue,
            double rate,
            String region,
            double ratio,
            int limit,
            RegionalSpendLimitManifestStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.rate = rate;
        this.region = region;
        this.ratio = ratio;
        this.limit = limit;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getRegion() {
        return region;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getLimit() {
        return limit;
    }

    public RegionalSpendLimitManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalSpendLimitManifestStatus status) {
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

    public boolean canMoveTo(RegionalSpendLimitManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalSpendLimitManifestStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RegionalSpendLimitManifestStatus.PUBLISHED || next == RegionalSpendLimitManifestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RegionalSpendLimitManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalSpendLimitManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional spend limit manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(rate * floorValue * 100.0) / 100.0;
    }

    public RegionalSpendLimitManifest copy() {
        return new RegionalSpendLimitManifest(code, name, floorValue, rate, region, ratio, limit, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
