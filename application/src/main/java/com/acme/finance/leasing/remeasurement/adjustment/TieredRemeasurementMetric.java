package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tiered remeasurement metric, with what the planners need to act on it. */
public final class TieredRemeasurementMetric {
    private String code;
    private String name;
    private final Map<String, String> attributes;
    private int quantity;
    private String reviewer;
    private final int durationMinutes;
    private final int limit;
    private TieredRemeasurementMetricStatus status;

    public TieredRemeasurementMetric(
            String code,
            String name,
            Map<String, String> attributes,
            int quantity,
            String reviewer,
            int durationMinutes,
            int limit,
            TieredRemeasurementMetricStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.quantity = quantity;
        this.reviewer = reviewer;
        this.durationMinutes = durationMinutes;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getLimit() {
        return limit;
    }

    public TieredRemeasurementMetricStatus getStatus() {
        return status;
    }

    public void setStatus(TieredRemeasurementMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredRemeasurementMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredRemeasurementMetricStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == TieredRemeasurementMetricStatus.REJECTED;
            }
            case REJECTED -> {
                return next == TieredRemeasurementMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TieredRemeasurementMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered remeasurement metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double netExposure() {
        return Math.round((double) quantity * (double) limit * 100.0) / 100.0;
    }

    public TieredRemeasurementMetric copy() {
        return new TieredRemeasurementMetric(
                code,
                name,
                attributes,
                quantity,
                reviewer,
                durationMinutes,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
