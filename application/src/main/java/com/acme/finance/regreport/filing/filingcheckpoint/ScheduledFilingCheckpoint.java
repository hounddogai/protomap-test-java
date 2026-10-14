package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A scheduled filing checkpoint as the filing team keeps it. */
public final class ScheduledFilingCheckpoint {
    private final String code;
    private final String name;
    private final String region;
    private final String costCenter;
    private final double ceiling;
    private final double minimum;
    private final int attempts;
    private final Map<String, String> attributes;
    private final String description;
    private final double discount;
    private int expiresAt;
    private ScheduledFilingCheckpointStatus status;

    public ScheduledFilingCheckpoint(
            String code,
            String name,
            String region,
            String costCenter,
            double ceiling,
            double minimum,
            int attempts,
            Map<String, String> attributes,
            String description,
            double discount,
            int expiresAt,
            ScheduledFilingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.costCenter = costCenter;
        this.ceiling = ceiling;
        this.minimum = minimum;
        this.attempts = attempts;
        this.attributes = attributes;
        this.description = description;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getAttempts() {
        return attempts;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ScheduledFilingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFilingCheckpointStatus status) {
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

    public boolean canMoveTo(ScheduledFilingCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledFilingCheckpointStatus.RESOLVED || next == ScheduledFilingCheckpointStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ScheduledFilingCheckpointStatus.RESOLVED || next == ScheduledFilingCheckpointStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ScheduledFilingCheckpointStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ScheduledFilingCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledFilingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled filing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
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

    public double projectedLoad() {
        return Math.round(((double) attempts - discount) * 100.0) / 100.0;
    }

    public ScheduledFilingCheckpoint copy() {
        return new ScheduledFilingCheckpoint(
                code,
                name,
                region,
                costCenter,
                ceiling,
                minimum,
                attempts,
                attributes,
                description,
                discount,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
