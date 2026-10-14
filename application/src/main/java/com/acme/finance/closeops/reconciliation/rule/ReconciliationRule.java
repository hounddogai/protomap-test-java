package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;

/** One reconciliation rule, with what the planners need to act on it. */
public final class ReconciliationRule {
    private final String code;
    private final String label;
    private final int graceDays;
    private final String segment;
    private String region;
    private int durationMinutes;
    private final double cost;
    private double threshold;
    private final boolean visible;
    private final double maximum;
    private ReconciliationRuleStatus status;

    public ReconciliationRule(
            String code,
            String label,
            int graceDays,
            String segment,
            String region,
            int durationMinutes,
            double cost,
            double threshold,
            boolean visible,
            double maximum,
            ReconciliationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.segment = segment;
        this.region = region;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.threshold = threshold;
        this.visible = visible;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSegment() {
        return segment;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public ReconciliationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReconciliationRuleStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ReconciliationRuleStatus.REVOKED || next == ReconciliationRuleStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) graceDays - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ReconciliationRule copy() {
        return new ReconciliationRule(
                code,
                label,
                graceDays,
                segment,
                region,
                durationMinutes,
                cost,
                threshold,
                visible,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
