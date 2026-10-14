package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;

/** One manual covenant digest, with what the planners need to act on it. */
public final class ManualCovenantDigest {
    private String code;
    private final String name;
    private int capacity;
    private final String description;
    private int createdAt;
    private final String checksum;
    private final double cost;
    private double ceiling;
    private final String category;
    private final int valueDate;
    private ManualCovenantDigestStatus status;

    public ManualCovenantDigest(
            String code,
            String name,
            int capacity,
            String description,
            int createdAt,
            String checksum,
            double cost,
            double ceiling,
            String category,
            int valueDate,
            ManualCovenantDigestStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.description = description;
        this.createdAt = createdAt;
        this.checksum = checksum;
        this.cost = cost;
        this.ceiling = ceiling;
        this.category = category;
        this.valueDate = valueDate;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getCategory() {
        return category;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ManualCovenantDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCovenantDigestStatus status) {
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

    public boolean canMoveTo(ManualCovenantDigestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualCovenantDigestStatus.READY || next == ManualCovenantDigestStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ManualCovenantDigestStatus.DRAINING || next == ManualCovenantDigestStatus.STOPPED;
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

    public void moveTo(ManualCovenantDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual covenant digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) createdAt + (double) capacity) * 100.0) / 100.0;
    }

    public ManualCovenantDigest copy() {
        return new ManualCovenantDigest(
                code,
                name,
                capacity,
                description,
                createdAt,
                checksum,
                cost,
                ceiling,
                category,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
