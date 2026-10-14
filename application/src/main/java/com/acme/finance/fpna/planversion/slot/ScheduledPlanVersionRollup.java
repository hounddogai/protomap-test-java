package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A scheduled plan version rollup. Its code is unique within a tenant. */
public final class ScheduledPlanVersionRollup {
    private final String code;
    private String label;
    private final boolean approved;
    private final int capacity;
    private final Map<String, String> attributes;
    private final double threshold;
    private final double amount;
    private int batchSize;
    private ScheduledPlanVersionRollupStatus status;

    public ScheduledPlanVersionRollup(
            String code,
            String label,
            boolean approved,
            int capacity,
            Map<String, String> attributes,
            double threshold,
            double amount,
            int batchSize,
            ScheduledPlanVersionRollupStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.capacity = capacity;
        this.attributes = attributes;
        this.threshold = threshold;
        this.amount = amount;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCapacity() {
        return capacity;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getAmount() {
        return amount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public ScheduledPlanVersionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPlanVersionRollupStatus status) {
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

    public boolean canMoveTo(ScheduledPlanVersionRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScheduledPlanVersionRollupStatus.DRAINING;
            }
            case WARMING -> {
                return next == ScheduledPlanVersionRollupStatus.DRAINING;
            }
            case READY -> {
                return next == ScheduledPlanVersionRollupStatus.DRAINING || next == ScheduledPlanVersionRollupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScheduledPlanVersionRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPlanVersionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled plan version rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled plan version rollup", code);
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
        return Math.round((amount + threshold) * 100.0) / 100.0;
    }

    public ScheduledPlanVersionRollup copy() {
        return new ScheduledPlanVersionRollup(
                code,
                label,
                approved,
                capacity,
                attributes,
                threshold,
                amount,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
