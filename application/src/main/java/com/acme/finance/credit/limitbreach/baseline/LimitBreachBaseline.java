package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.text.Text;

/** A limit breach baseline. Its code is unique within a tenant. */
public final class LimitBreachBaseline {
    private final String code;
    private final String name;
    private final String reviewer;
    private final double exposure;
    private final int priority;
    private int version;
    private final int graceDays;
    private final double floorValue;
    private int updatedAt;
    private final double taxRate;
    private final boolean approved;
    private LimitBreachBaselineStatus status;

    public LimitBreachBaseline(
            String code,
            String name,
            String reviewer,
            double exposure,
            int priority,
            int version,
            int graceDays,
            double floorValue,
            int updatedAt,
            double taxRate,
            boolean approved,
            LimitBreachBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.priority = priority;
        this.version = version;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.taxRate = taxRate;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public int getPriority() {
        return priority;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public LimitBreachBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LimitBreachBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "limit breach baseline", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) graceDays - (double) updatedAt) * 100.0) / 100.0;
    }

    public LimitBreachBaseline copy() {
        return new LimitBreachBaseline(
                code,
                name,
                reviewer,
                exposure,
                priority,
                version,
                graceDays,
                floorValue,
                updatedAt,
                taxRate,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
