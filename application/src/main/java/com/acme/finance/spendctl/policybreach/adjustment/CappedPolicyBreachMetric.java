package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;

/** One capped policy breach metric, with what the planners need to act on it. */
public final class CappedPolicyBreachMetric {
    private final String code;
    private final String title;
    private final int windowDays;
    private String segment;
    private int capacity;
    private final double budget;
    private int tenorDays;
    private CappedPolicyBreachMetricStatus status;

    public CappedPolicyBreachMetric(
            String code,
            String title,
            int windowDays,
            String segment,
            int capacity,
            double budget,
            int tenorDays,
            CappedPolicyBreachMetricStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.segment = segment;
        this.capacity = capacity;
        this.budget = budget;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getBudget() {
        return budget;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public CappedPolicyBreachMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPolicyBreachMetricStatus status) {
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

    public boolean canMoveTo(CappedPolicyBreachMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CappedPolicyBreachMetricStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedPolicyBreachMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped policy breach metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) capacity - (double) tenorDays) * 100.0) / 100.0;
    }

    public CappedPolicyBreachMetric copy() {
        return new CappedPolicyBreachMetric(code, title, windowDays, segment, capacity, budget, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
