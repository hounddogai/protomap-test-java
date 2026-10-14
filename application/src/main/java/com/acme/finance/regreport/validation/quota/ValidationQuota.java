package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation quota. Its code is unique within a tenant. */
public final class ValidationQuota {
    private final String code;
    private String name;
    private int tenorDays;
    private final List<String> tags;
    private final double floorValue;
    private int graceDays;
    private int limit;
    private int expiresAt;
    private String region;
    private ValidationQuotaStatus status;

    public ValidationQuota(
            String code,
            String name,
            int tenorDays,
            List<String> tags,
            double floorValue,
            int graceDays,
            int limit,
            int expiresAt,
            String region,
            ValidationQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.tags = tags;
        this.floorValue = floorValue;
        this.graceDays = graceDays;
        this.limit = limit;
        this.expiresAt = expiresAt;
        this.region = region;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public ValidationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationQuotaStatus status) {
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

    public boolean canMoveTo(ValidationQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ValidationQuotaStatus.DRAINING;
            }
            case WARMING -> {
                return next == ValidationQuotaStatus.DRAINING || next == ValidationQuotaStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ValidationQuotaStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ValidationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "validation quota", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round(((double) tenorDays - (double) limit) * 100.0) / 100.0;
    }

    public ValidationQuota copy() {
        return new ValidationQuota(
                code,
                name,
                tenorDays,
                tags,
                floorValue,
                graceDays,
                limit,
                expiresAt,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
