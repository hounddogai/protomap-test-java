package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;

/** The record of a legacy performance obligation preference and its current status. */
public final class LegacyPerformanceObligationPreference {
    private final String code;
    private final String name;
    private final double ceiling;
    private final double discount;
    private final int capacity;
    private final String source;
    private int expiresAt;
    private int version;
    private final double budget;
    private final double floorValue;
    private final double principal;
    private LegacyPerformanceObligationPreferenceStatus status;

    public LegacyPerformanceObligationPreference(
            String code,
            String name,
            double ceiling,
            double discount,
            int capacity,
            String source,
            int expiresAt,
            int version,
            double budget,
            double floorValue,
            double principal,
            LegacyPerformanceObligationPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.discount = discount;
        this.capacity = capacity;
        this.source = source;
        this.expiresAt = expiresAt;
        this.version = version;
        this.budget = budget;
        this.floorValue = floorValue;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getDiscount() {
        return discount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getPrincipal() {
        return principal;
    }

    public LegacyPerformanceObligationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPerformanceObligationPreferenceStatus status) {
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

    public boolean canMoveTo(LegacyPerformanceObligationPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LegacyPerformanceObligationPreferenceStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyPerformanceObligationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy performance obligation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round(ceiling * budget * 100.0) / 100.0;
    }

    public LegacyPerformanceObligationPreference copy() {
        return new LegacyPerformanceObligationPreference(
                code,
                name,
                ceiling,
                discount,
                capacity,
                source,
                expiresAt,
                version,
                budget,
                floorValue,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
