package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One period close bundle, with what the planners need to act on it. */
public final class PeriodCloseBundle {
    private String code;
    private String label;
    private final double score;
    private final Map<String, String> attributes;
    private String externalRef;
    private final int graceDays;
    private final double exposure;
    private final int retries;
    private String region;
    private final String name;
    private PeriodCloseBundleStatus status;

    public PeriodCloseBundle(
            String code,
            String label,
            double score,
            Map<String, String> attributes,
            String externalRef,
            int graceDays,
            double exposure,
            int retries,
            String region,
            String name,
            PeriodCloseBundleStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.attributes = attributes;
        this.externalRef = externalRef;
        this.graceDays = graceDays;
        this.exposure = exposure;
        this.retries = retries;
        this.region = region;
        this.name = name;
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

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getExposure() {
        return exposure;
    }

    public int getRetries() {
        return retries;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getName() {
        return name;
    }

    public PeriodCloseBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PeriodCloseBundleStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PeriodCloseBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close bundle %s cannot move from %s to %s", code, status, next));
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

    public double adjustedExposure() {
        return Math.round((double) graceDays * score * 100.0) / 100.0;
    }

    public PeriodCloseBundle copy() {
        return new PeriodCloseBundle(
                code,
                label,
                score,
                attributes,
                externalRef,
                graceDays,
                exposure,
                retries,
                region,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
