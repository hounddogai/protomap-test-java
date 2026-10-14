package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual lease rollup as the lease team keeps it. */
public final class ManualLeaseRollup {
    private final String code;
    private String name;
    private String country;
    private int graceDays;
    private final boolean archived;
    private final double cost;
    private final double fxRate;
    private final Map<String, String> attributes;
    private ManualLeaseRollupStatus status;

    public ManualLeaseRollup(
            String code,
            String name,
            String country,
            int graceDays,
            boolean archived,
            double cost,
            double fxRate,
            Map<String, String> attributes,
            ManualLeaseRollupStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.graceDays = graceDays;
        this.archived = archived;
        this.cost = cost;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public double getFxRate() {
        return fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ManualLeaseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLeaseRollupStatus status) {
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

    public boolean canMoveTo(ManualLeaseRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ManualLeaseRollupStatus.DONE || next == ManualLeaseRollupStatus.FAILED;
            }
            case DONE -> {
                return next == ManualLeaseRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualLeaseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual lease rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual lease rollup", code);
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

    public double netExposure() {
        return Math.round((fxRate + (double) graceDays) * 100.0) / 100.0;
    }

    public ManualLeaseRollup copy() {
        return new ManualLeaseRollup(code, name, country, graceDays, archived, cost, fxRate, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
