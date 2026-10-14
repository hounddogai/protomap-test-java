package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a pool rollup and its current status. */
public final class PoolRollup {
    private String code;
    private String name;
    private int startsAt;
    private double ceiling;
    private final Map<String, String> attributes;
    private PoolRollupStatus status;

    public PoolRollup(
            String code,
            String name,
            int startsAt,
            double ceiling,
            Map<String, String> attributes,
            PoolRollupStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.attributes = attributes;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PoolRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PoolRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == PoolRollupStatus.RUNNING || next == PoolRollupStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pool rollup", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedValue() {
        return Math.round(((double) startsAt - ceiling) * 100.0) / 100.0;
    }

    public PoolRollup copy() {
        return new PoolRollup(code, name, startsAt, ceiling, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
