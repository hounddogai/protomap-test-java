package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One liquidity estimate, with what the planners need to act on it. */
public final class LiquidityEstimate {
    private final String code;
    private final String label;
    private final double rate;
    private final Map<String, String> attributes;
    private final int attempts;
    private final String source;
    private final int windowDays;
    private LiquidityEstimateStatus status;

    public LiquidityEstimate(
            String code,
            String label,
            double rate,
            Map<String, String> attributes,
            int attempts,
            String source,
            int windowDays,
            LiquidityEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.attributes = attributes;
        this.attempts = attempts;
        this.source = source;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSource() {
        return source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public LiquidityEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityEstimateStatus status) {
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

    public boolean canMoveTo(LiquidityEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LiquidityEstimateStatus.VALIDATED || next == LiquidityEstimateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == LiquidityEstimateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LiquidityEstimateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double netExposure() {
        return Math.round(((double) attempts - (double) windowDays) * 100.0) / 100.0;
    }

    public LiquidityEstimate copy() {
        return new LiquidityEstimate(code, label, rate, attributes, attempts, source, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
