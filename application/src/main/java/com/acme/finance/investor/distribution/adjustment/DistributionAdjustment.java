package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a distribution adjustment and its current status. */
public final class DistributionAdjustment {
    private String code;
    private String label;
    private final String segment;
    private double principal;
    private double weight;
    private DistributionAdjustmentStatus status;

    public DistributionAdjustment(
            String code,
            String label,
            String segment,
            double principal,
            double weight,
            DistributionAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.principal = principal;
        this.weight = weight;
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

    public String getSegment() {
        return segment;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public DistributionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DistributionAdjustmentStatus.ACTIVE;
            }
            case PENDING -> {
                return next == DistributionAdjustmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DistributionAdjustmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DistributionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((weight - principal) * 100.0) / 100.0;
    }

    public DistributionAdjustment copy() {
        return new DistributionAdjustment(code, label, segment, principal, weight, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
