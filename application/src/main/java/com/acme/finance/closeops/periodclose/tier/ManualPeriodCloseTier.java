package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.text.Text;

/** A manual period close tier. Its code is unique within a tenant. */
public final class ManualPeriodCloseTier {
    private String code;
    private String name;
    private final double weight;
    private int batchSize;
    private int createdAt;
    private final int windowDays;
    private int version;
    private final double cost;
    private final double threshold;
    private ManualPeriodCloseTierStatus status;

    public ManualPeriodCloseTier(
            String code,
            String name,
            double weight,
            int batchSize,
            int createdAt,
            int windowDays,
            int version,
            double cost,
            double threshold,
            ManualPeriodCloseTierStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.version = version;
        this.cost = cost;
        this.threshold = threshold;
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

    public double getWeight() {
        return weight;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCost() {
        return cost;
    }

    public double getThreshold() {
        return threshold;
    }

    public ManualPeriodCloseTierStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPeriodCloseTierStatus status) {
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

    public boolean canMoveTo(ManualPeriodCloseTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ManualPeriodCloseTierStatus.EXPIRED;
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

    public void moveTo(ManualPeriodCloseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual period close tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "manual period close tier", code);
    }

    public double projectedLoad() {
        return Math.round((threshold - weight) * 100.0) / 100.0;
    }

    public ManualPeriodCloseTier copy() {
        return new ManualPeriodCloseTier(
                code,
                name,
                weight,
                batchSize,
                createdAt,
                windowDays,
                version,
                cost,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
