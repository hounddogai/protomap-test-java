package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a distribution bundle and its current status. */
public final class DistributionBundle {
    private String code;
    private String name;
    private double rate;
    private final String unit;
    private final boolean archived;
    private final int priority;
    private DistributionBundleStatus status;

    public DistributionBundle(
            String code,
            String name,
            double rate,
            String unit,
            boolean archived,
            int priority,
            DistributionBundleStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.unit = unit;
        this.archived = archived;
        this.priority = priority;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getPriority() {
        return priority;
    }

    public DistributionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionBundleStatus status) {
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

    public boolean canMoveTo(DistributionBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DistributionBundleStatus.APPROVED || next == DistributionBundleStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DistributionBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DistributionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round((rate + (double) priority) * 100.0) / 100.0;
    }

    public DistributionBundle copy() {
        return new DistributionBundle(code, name, rate, unit, archived, priority, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
