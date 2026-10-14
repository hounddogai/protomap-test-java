package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;

/** A period close batch as the period close team keeps it. */
public final class PeriodCloseBatch {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final int windowDays;
    private int createdAt;
    private final int capacity;
    private final double principal;
    private final double floorValue;
    private final double cost;
    private final boolean pinned;
    private final double weight;
    private PeriodCloseBatchStatus status;

    public PeriodCloseBatch(
            String code,
            String name,
            String fiscalPeriod,
            int windowDays,
            int createdAt,
            int capacity,
            double principal,
            double floorValue,
            double cost,
            boolean pinned,
            double weight,
            PeriodCloseBatchStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.capacity = capacity;
        this.principal = principal;
        this.floorValue = floorValue;
        this.cost = cost;
        this.pinned = pinned;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getCost() {
        return cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public PeriodCloseBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseBatchStatus status) {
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

    public boolean canMoveTo(PeriodCloseBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PeriodCloseBatchStatus.REJECTED || next == PeriodCloseBatchStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PeriodCloseBatchStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) capacity + floorValue) * 100.0) / 100.0;
    }

    public PeriodCloseBatch copy() {
        return new PeriodCloseBatch(
                code,
                name,
                fiscalPeriod,
                windowDays,
                createdAt,
                capacity,
                principal,
                floorValue,
                cost,
                pinned,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
