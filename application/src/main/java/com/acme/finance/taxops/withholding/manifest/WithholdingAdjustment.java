package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A withholding adjustment. Its code is unique within a tenant. */
public final class WithholdingAdjustment {
    private final String code;
    private String label;
    private final int priority;
    private String costCenter;
    private final boolean active;
    private double score;
    private String segment;
    private final String region;
    private final double taxRate;
    private final Map<String, String> attributes;
    private WithholdingAdjustmentStatus status;

    public WithholdingAdjustment(
            String code,
            String label,
            int priority,
            String costCenter,
            boolean active,
            double score,
            String segment,
            String region,
            double taxRate,
            Map<String, String> attributes,
            WithholdingAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.costCenter = costCenter;
        this.active = active;
        this.score = score;
        this.segment = segment;
        this.region = region;
        this.taxRate = taxRate;
        this.attributes = attributes;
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

    public int getPriority() {
        return priority;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getRegion() {
        return region;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public WithholdingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingAdjustmentStatus status) {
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

    public boolean canMoveTo(WithholdingAdjustmentStatus next) {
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
                return next == WithholdingAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == WithholdingAdjustmentStatus.COMPLETED || next == WithholdingAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WithholdingAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding adjustment %s cannot move from %s to %s", code, status, next));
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

    public double weightedValue() {
        return Math.round(((double) priority - taxRate) * 100.0) / 100.0;
    }

    public WithholdingAdjustment copy() {
        return new WithholdingAdjustment(
                code,
                label,
                priority,
                costCenter,
                active,
                score,
                segment,
                region,
                taxRate,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
