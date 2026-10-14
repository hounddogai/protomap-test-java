package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a distribution profile and its current status. */
public final class DistributionProfile {
    private final String code;
    private String label;
    private final String notes;
    private final double cost;
    private String currency;
    private final int limit;
    private DistributionProfileStatus status;

    public DistributionProfile(
            String code,
            String label,
            String notes,
            double cost,
            String currency,
            int limit,
            DistributionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.cost = cost;
        this.currency = currency;
        this.limit = limit;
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

    public String getNotes() {
        return notes;
    }

    public double getCost() {
        return cost;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getLimit() {
        return limit;
    }

    public DistributionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionProfileStatus status) {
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

    public boolean canMoveTo(DistributionProfileStatus next) {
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
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DistributionProfileStatus.COMPLETED || next == DistributionProfileStatus.CANCELLED;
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

    public void moveTo(DistributionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution profile", code);
    }

    public double weightedExposure() {
        return Math.round(((double) limit - cost) * 100.0) / 100.0;
    }

    public DistributionProfile copy() {
        return new DistributionProfile(code, label, notes, cost, currency, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
