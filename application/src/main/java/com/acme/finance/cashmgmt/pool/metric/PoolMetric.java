package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.text.Text;

/** A pool metric. Its code is unique within a tenant. */
public final class PoolMetric {
    private String code;
    private final String label;
    private int createdAt;
    private String region;
    private String country;
    private PoolMetricStatus status;

    public PoolMetric(
            String code,
            String label,
            int createdAt,
            String region,
            String country,
            PoolMetricStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.region = region;
        this.country = country;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public PoolMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PoolMetricStatus status) {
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

    public boolean canMoveTo(PoolMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PoolMetricStatus.ACTIVE || next == PoolMetricStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == PoolMetricStatus.SUSPENDED || next == PoolMetricStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PoolMetricStatus.CLOSED;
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

    public void moveTo(PoolMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public PoolMetric copy() {
        return new PoolMetric(code, label, createdAt, region, country, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
