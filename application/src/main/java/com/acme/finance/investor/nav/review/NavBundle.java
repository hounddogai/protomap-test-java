package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.text.Text;

/** A nav bundle. Its code is unique within a tenant. */
public final class NavBundle {
    private final String code;
    private String name;
    private String checksum;
    private double cost;
    private final double threshold;
    private final double floorValue;
    private NavBundleStatus status;

    public NavBundle(
            String code,
            String name,
            String checksum,
            double cost,
            double threshold,
            double floorValue,
            NavBundleStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.cost = cost;
        this.threshold = threshold;
        this.floorValue = floorValue;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public NavBundleStatus getStatus() {
        return status;
    }

    public void setStatus(NavBundleStatus status) {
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

    public boolean canMoveTo(NavBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavBundleStatus.REVOKED || next == NavBundleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == NavBundleStatus.REVOKED || next == NavBundleStatus.EXPIRED;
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

    public void moveTo(NavBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nav bundle", code);
    }

    public double netLoad() {
        return Math.round((threshold + cost) * 100.0) / 100.0;
    }

    public NavBundle copy() {
        return new NavBundle(code, name, checksum, cost, threshold, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
