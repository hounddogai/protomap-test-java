package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a rolling remeasurement summary and its current status. */
public final class RollingRemeasurementSummary {
    private String code;
    private final String title;
    private final double fxRate;
    private double budget;
    private int endsAt;
    private int version;
    private final int windowDays;
    private final String source;
    private String label;
    private final int batchSize;
    private final Map<String, String> attributes;
    private RollingRemeasurementSummaryStatus status;

    public RollingRemeasurementSummary(
            String code,
            String title,
            double fxRate,
            double budget,
            int endsAt,
            int version,
            int windowDays,
            String source,
            String label,
            int batchSize,
            Map<String, String> attributes,
            RollingRemeasurementSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.budget = budget;
        this.endsAt = endsAt;
        this.version = version;
        this.windowDays = windowDays;
        this.source = source;
        this.label = label;
        this.batchSize = batchSize;
        this.attributes = attributes;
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

    public double getFxRate() {
        return fxRate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RollingRemeasurementSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRemeasurementSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingRemeasurementSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingRemeasurementSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling remeasurement summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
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
        return Math.round(budget * (double) endsAt * 100.0) / 100.0;
    }

    public RollingRemeasurementSummary copy() {
        return new RollingRemeasurementSummary(
                code,
                title,
                fxRate,
                budget,
                endsAt,
                version,
                windowDays,
                source,
                label,
                batchSize,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
