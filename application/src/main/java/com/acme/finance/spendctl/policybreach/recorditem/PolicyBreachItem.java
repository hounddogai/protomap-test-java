package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.text.Text;

/** A policy breach item. Its code is unique within a tenant. */
public final class PolicyBreachItem {
    private String code;
    private final String name;
    private final boolean pinned;
    private final String costCenter;
    private String channel;
    private final double rate;
    private final int priority;
    private final String timezone;
    private final String entityCode;
    private final double fxRate;
    private final double floorValue;
    private PolicyBreachItemStatus status;

    public PolicyBreachItem(
            String code,
            String name,
            boolean pinned,
            String costCenter,
            String channel,
            double rate,
            int priority,
            String timezone,
            String entityCode,
            double fxRate,
            double floorValue,
            PolicyBreachItemStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.costCenter = costCenter;
        this.channel = channel;
        this.rate = rate;
        this.priority = priority;
        this.timezone = timezone;
        this.entityCode = entityCode;
        this.fxRate = fxRate;
        this.floorValue = floorValue;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getRate() {
        return rate;
    }

    public int getPriority() {
        return priority;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PolicyBreachItemStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachItemStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachItemStatus.IN_REVIEW || next == PolicyBreachItemStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == PolicyBreachItemStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round((floorValue - fxRate) * 100.0) / 100.0;
    }

    public PolicyBreachItem copy() {
        return new PolicyBreachItem(
                code,
                name,
                pinned,
                costCenter,
                channel,
                rate,
                priority,
                timezone,
                entityCode,
                fxRate,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
