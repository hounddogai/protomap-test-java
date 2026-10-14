package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;

/** The record of a strict pool override and its current status. */
public final class StrictPoolOverride {
    private String code;
    private String title;
    private int updatedAt;
    private final double amount;
    private final String timezone;
    private final int priority;
    private final double exposure;
    private final double rate;
    private String entityCode;
    private int version;
    private StrictPoolOverrideStatus status;

    public StrictPoolOverride(
            String code,
            String title,
            int updatedAt,
            double amount,
            String timezone,
            int priority,
            double exposure,
            double rate,
            String entityCode,
            int version,
            StrictPoolOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.amount = amount;
        this.timezone = timezone;
        this.priority = priority;
        this.exposure = exposure;
        this.rate = rate;
        this.entityCode = entityCode;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getPriority() {
        return priority;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRate() {
        return rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public StrictPoolOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPoolOverrideStatus status) {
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

    public boolean canMoveTo(StrictPoolOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StrictPoolOverrideStatus.APPROVED || next == StrictPoolOverrideStatus.REJECTED;
            }
            case APPROVED -> {
                return next == StrictPoolOverrideStatus.REJECTED || next == StrictPoolOverrideStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == StrictPoolOverrideStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictPoolOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict pool override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((double) version * amount * 100.0) / 100.0;
    }

    public StrictPoolOverride copy() {
        return new StrictPoolOverride(
                code,
                title,
                updatedAt,
                amount,
                timezone,
                priority,
                exposure,
                rate,
                entityCode,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
