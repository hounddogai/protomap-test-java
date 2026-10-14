package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending liquidity variance as the liquidity team keeps it. */
public final class PendingLiquidityVariance {
    private final String code;
    private final String label;
    private final double maximum;
    private final boolean visible;
    private final double weight;
    private final Map<String, String> attributes;
    private PendingLiquidityVarianceStatus status;

    public PendingLiquidityVariance(
            String code,
            String label,
            double maximum,
            boolean visible,
            double weight,
            Map<String, String> attributes,
            PendingLiquidityVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.visible = visible;
        this.weight = weight;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getWeight() {
        return weight;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PendingLiquidityVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLiquidityVarianceStatus status) {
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

    public boolean canMoveTo(PendingLiquidityVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingLiquidityVarianceStatus.DONE;
            }
            case QUEUED -> {
                return next == PendingLiquidityVarianceStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PendingLiquidityVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending liquidity variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double adjustedVolume() {
        return Math.round((maximum + weight) * 100.0) / 100.0;
    }

    public PendingLiquidityVariance copy() {
        return new PendingLiquidityVariance(code, label, maximum, visible, weight, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
