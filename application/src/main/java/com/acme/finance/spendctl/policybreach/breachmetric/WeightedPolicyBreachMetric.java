package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.text.Text;

/** The record of a weighted policy breach metric and its current status. */
public final class WeightedPolicyBreachMetric {
    private final String code;
    private final String title;
    private final boolean active;
    private final String segment;
    private final String source;
    private final double weight;
    private final String invoiceRef;
    private final double rate;
    private final String ownerId;
    private WeightedPolicyBreachMetricStatus status;

    public WeightedPolicyBreachMetric(
            String code,
            String title,
            boolean active,
            String segment,
            String source,
            double weight,
            String invoiceRef,
            double rate,
            String ownerId,
            WeightedPolicyBreachMetricStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.segment = segment;
        this.source = source;
        this.weight = weight;
        this.invoiceRef = invoiceRef;
        this.rate = rate;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public String getSegment() {
        return segment;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getRate() {
        return rate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public WeightedPolicyBreachMetricStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPolicyBreachMetricStatus status) {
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

    public boolean canMoveTo(WeightedPolicyBreachMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedPolicyBreachMetricStatus.ACTIVE || next == WeightedPolicyBreachMetricStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == WeightedPolicyBreachMetricStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == WeightedPolicyBreachMetricStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPolicyBreachMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted policy breach metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted policy breach metric", code);
    }

    public double adjustedTotal() {
        return Math.round(weight * rate * 100.0) / 100.0;
    }

    public WeightedPolicyBreachMetric copy() {
        return new WeightedPolicyBreachMetric(
                code,
                title,
                active,
                segment,
                source,
                weight,
                invoiceRef,
                rate,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
