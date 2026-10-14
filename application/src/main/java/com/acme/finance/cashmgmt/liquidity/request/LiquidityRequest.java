package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A liquidity request as the liquidity team keeps it. */
public final class LiquidityRequest {
    private final String code;
    private final String label;
    private final boolean pinned;
    private double exposure;
    private int quantity;
    private final Map<String, String> attributes;
    private final double ratio;
    private int tenorDays;
    private final int batchSize;
    private final String reviewer;
    private String unit;
    private LiquidityRequestStatus status;

    public LiquidityRequest(
            String code,
            String label,
            boolean pinned,
            double exposure,
            int quantity,
            Map<String, String> attributes,
            double ratio,
            int tenorDays,
            int batchSize,
            String reviewer,
            String unit,
            LiquidityRequestStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.exposure = exposure;
        this.quantity = quantity;
        this.attributes = attributes;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.batchSize = batchSize;
        this.reviewer = reviewer;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public LiquidityRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityRequestStatus status) {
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

    public boolean canMoveTo(LiquidityRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LiquidityRequestStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "liquidity request", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveVolume() {
        return Math.round(((double) batchSize - exposure) * 100.0) / 100.0;
    }

    public LiquidityRequest copy() {
        return new LiquidityRequest(
                code,
                label,
                pinned,
                exposure,
                quantity,
                attributes,
                ratio,
                tenorDays,
                batchSize,
                reviewer,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
