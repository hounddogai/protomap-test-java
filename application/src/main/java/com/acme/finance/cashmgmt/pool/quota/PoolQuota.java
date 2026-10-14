package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.text.Text;

/** The record of a pool quota and its current status. */
public final class PoolQuota {
    private String code;
    private String label;
    private String region;
    private int priority;
    private int updatedAt;
    private PoolQuotaStatus status;

    public PoolQuota(String code, String label, String region, int priority, int updatedAt, PoolQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.priority = priority;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PoolQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PoolQuotaStatus status) {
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

    public boolean canMoveTo(PoolQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PoolQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedExposure() {
        return Math.round((double) priority * (double) updatedAt * 100.0) / 100.0;
    }

    public PoolQuota copy() {
        return new PoolQuota(code, label, region, priority, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
