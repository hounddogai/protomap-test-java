package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;

/** A global liquidity mapping as the liquidity team keeps it. */
public final class GlobalLiquidityMapping {
    private String code;
    private final String label;
    private String region;
    private final boolean visible;
    private int startsAt;
    private GlobalLiquidityMappingStatus status;

    public GlobalLiquidityMapping(
            String code,
            String label,
            String region,
            boolean visible,
            int startsAt,
            GlobalLiquidityMappingStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.visible = visible;
        this.startsAt = startsAt;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public GlobalLiquidityMappingStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLiquidityMappingStatus status) {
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

    public boolean canMoveTo(GlobalLiquidityMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalLiquidityMappingStatus.REOPENED || next == GlobalLiquidityMappingStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == GlobalLiquidityMappingStatus.REOPENED || next == GlobalLiquidityMappingStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == GlobalLiquidityMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalLiquidityMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global liquidity mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public GlobalLiquidityMapping copy() {
        return new GlobalLiquidityMapping(code, label, region, visible, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
