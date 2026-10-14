package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A strict performance obligation checkpoint. Its code is unique within a tenant. */
public final class StrictPerformanceObligationCheckpoint {
    private String code;
    private String title;
    private final double budget;
    private final double cost;
    private final String timezone;
    private final String reviewer;
    private final double taxRate;
    private double ceiling;
    private final Map<String, String> attributes;
    private final double exposure;
    private StrictPerformanceObligationCheckpointStatus status;

    public StrictPerformanceObligationCheckpoint(
            String code,
            String title,
            double budget,
            double cost,
            String timezone,
            String reviewer,
            double taxRate,
            double ceiling,
            Map<String, String> attributes,
            double exposure,
            StrictPerformanceObligationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.cost = cost;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.taxRate = taxRate;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.exposure = exposure;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public double getCost() {
        return cost;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getExposure() {
        return exposure;
    }

    public StrictPerformanceObligationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPerformanceObligationCheckpointStatus status) {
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

    public boolean canMoveTo(StrictPerformanceObligationCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictPerformanceObligationCheckpointStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictPerformanceObligationCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictPerformanceObligationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict performance obligation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict performance obligation checkpoint", code);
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

    public double projectedValue() {
        return Math.round((cost - exposure) * 100.0) / 100.0;
    }

    public StrictPerformanceObligationCheckpoint copy() {
        return new StrictPerformanceObligationCheckpoint(
                code,
                title,
                budget,
                cost,
                timezone,
                reviewer,
                taxRate,
                ceiling,
                attributes,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
