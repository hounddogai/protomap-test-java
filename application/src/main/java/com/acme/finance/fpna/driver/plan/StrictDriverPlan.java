package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A strict driver plan as the driver team keeps it. */
public final class StrictDriverPlan {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final Map<String, String> attributes;
    private final double weight;
    private final String region;
    private final double maximum;
    private final String entityCode;
    private final String reviewer;
    private final String country;
    private final boolean active;
    private StrictDriverPlanStatus status;

    public StrictDriverPlan(
            String code,
            String name,
            int durationMinutes,
            Map<String, String> attributes,
            double weight,
            String region,
            double maximum,
            String entityCode,
            String reviewer,
            String country,
            boolean active,
            StrictDriverPlanStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.attributes = attributes;
        this.weight = weight;
        this.region = region;
        this.maximum = maximum;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.country = country;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getWeight() {
        return weight;
    }

    public String getRegion() {
        return region;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCountry() {
        return country;
    }

    public boolean isActive() {
        return active;
    }

    public StrictDriverPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDriverPlanStatus status) {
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

    public boolean canMoveTo(StrictDriverPlanStatus next) {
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
                return next == StrictDriverPlanStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictDriverPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict driver plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double weightedExposure() {
        return Math.round((weight - (double) durationMinutes) * 100.0) / 100.0;
    }

    public StrictDriverPlan copy() {
        return new StrictDriverPlan(
                code,
                name,
                durationMinutes,
                attributes,
                weight,
                region,
                maximum,
                entityCode,
                reviewer,
                country,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
