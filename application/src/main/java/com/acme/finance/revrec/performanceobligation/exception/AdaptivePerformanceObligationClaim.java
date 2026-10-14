package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One adaptive performance obligation claim, with what the planners need to act on it. */
public final class AdaptivePerformanceObligationClaim {
    private final String code;
    private final String name;
    private final double rate;
    private final String region;
    private final String label;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private AdaptivePerformanceObligationClaimStatus status;

    public AdaptivePerformanceObligationClaim(
            String code,
            String name,
            double rate,
            String region,
            String label,
            Map<String, String> attributes,
            int tenorDays,
            AdaptivePerformanceObligationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.region = region;
        this.label = label;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public String getRegion() {
        return region;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public AdaptivePerformanceObligationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePerformanceObligationClaimStatus status) {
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

    public boolean canMoveTo(AdaptivePerformanceObligationClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptivePerformanceObligationClaimStatus.VALIDATED || next == AdaptivePerformanceObligationClaimStatus.PUBLISHED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePerformanceObligationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive performance obligation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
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

    public double projectedExposure() {
        return Math.round(((double) tenorDays + rate) * 100.0) / 100.0;
    }

    public AdaptivePerformanceObligationClaim copy() {
        return new AdaptivePerformanceObligationClaim(code, name, rate, region, label, attributes, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
