package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;

/** A scheduled headcount plan metric as the headcount plan team keeps it. */
public final class ScheduledHeadcountPlanMetric {
    private String code;
    private final String name;
    private final boolean archived;
    private final int durationMinutes;
    private double taxRate;
    private final double approvalLimit;
    private final int tenorDays;
    private final double weight;
    private String segment;
    private final String externalRef;
    private ScheduledHeadcountPlanMetricStatus status;

    public ScheduledHeadcountPlanMetric(
            String code,
            String name,
            boolean archived,
            int durationMinutes,
            double taxRate,
            double approvalLimit,
            int tenorDays,
            double weight,
            String segment,
            String externalRef,
            ScheduledHeadcountPlanMetricStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.approvalLimit = approvalLimit;
        this.tenorDays = tenorDays;
        this.weight = weight;
        this.segment = segment;
        this.externalRef = externalRef;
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

    public boolean isArchived() {
        return archived;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public ScheduledHeadcountPlanMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledHeadcountPlanMetricStatus status) {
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

    public boolean canMoveTo(ScheduledHeadcountPlanMetricStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledHeadcountPlanMetricStatus.READY || next == ScheduledHeadcountPlanMetricStatus.STOPPED;
            }
            case READY -> {
                return next == ScheduledHeadcountPlanMetricStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledHeadcountPlanMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled headcount plan metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round(taxRate * weight * 100.0) / 100.0;
    }

    public ScheduledHeadcountPlanMetric copy() {
        return new ScheduledHeadcountPlanMetric(
                code,
                name,
                archived,
                durationMinutes,
                taxRate,
                approvalLimit,
                tenorDays,
                weight,
                segment,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
