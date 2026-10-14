package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.text.Text;

/** A rolling filing metric. Its code is unique within a tenant. */
public final class RollingFilingMetric {
    private final String code;
    private String name;
    private final boolean approved;
    private final int priority;
    private String description;
    private RollingFilingMetricStatus status;

    public RollingFilingMetric(
            String code,
            String name,
            boolean approved,
            int priority,
            String description,
            RollingFilingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.priority = priority;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public RollingFilingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingMetricStatus status) {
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

    public boolean canMoveTo(RollingFilingMetricStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RollingFilingMetricStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RollingFilingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling filing metric", code);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public RollingFilingMetric copy() {
        return new RollingFilingMetric(code, name, approved, priority, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
