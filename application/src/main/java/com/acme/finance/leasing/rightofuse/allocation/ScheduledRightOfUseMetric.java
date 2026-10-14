package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.text.Text;

/** One scheduled right of use metric, with what the planners need to act on it. */
public final class ScheduledRightOfUseMetric {
    private final String code;
    private final String name;
    private final double weight;
    private final String costCenter;
    private final String glAccount;
    private final String description;
    private final double threshold;
    private ScheduledRightOfUseMetricStatus status;

    public ScheduledRightOfUseMetric(
            String code,
            String name,
            double weight,
            String costCenter,
            String glAccount,
            String description,
            double threshold,
            ScheduledRightOfUseMetricStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.costCenter = costCenter;
        this.glAccount = glAccount;
        this.description = description;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getDescription() {
        return description;
    }

    public double getThreshold() {
        return threshold;
    }

    public ScheduledRightOfUseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRightOfUseMetricStatus status) {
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

    public boolean canMoveTo(ScheduledRightOfUseMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScheduledRightOfUseMetricStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledRightOfUseMetricStatus.COMPLETED || next == ScheduledRightOfUseMetricStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledRightOfUseMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRightOfUseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled right of use metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled right of use metric", code);
    }

    public double weightedLoad() {
        return Math.round((weight + threshold) * 100.0) / 100.0;
    }

    public ScheduledRightOfUseMetric copy() {
        return new ScheduledRightOfUseMetric(code, name, weight, costCenter, glAccount, description, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
