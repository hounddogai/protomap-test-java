package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;

/** A fallback deferral override as the deferral team keeps it. */
public final class FallbackDeferralOverride {
    private String code;
    private String name;
    private int durationMinutes;
    private int createdAt;
    private String ownerId;
    private String entityCode;
    private final int expiresAt;
    private final String title;
    private final String description;
    private FallbackDeferralOverrideStatus status;

    public FallbackDeferralOverride(
            String code,
            String name,
            int durationMinutes,
            int createdAt,
            String ownerId,
            String entityCode,
            int expiresAt,
            String title,
            String description,
            FallbackDeferralOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.expiresAt = expiresAt;
        this.title = title;
        this.description = description;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public FallbackDeferralOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDeferralOverrideStatus status) {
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

    public boolean canMoveTo(FallbackDeferralOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackDeferralOverrideStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FallbackDeferralOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDeferralOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback deferral override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fallback deferral override", code);
    }

    public double weightedVolume() {
        return Math.round(((double) durationMinutes + (double) createdAt) * 100.0) / 100.0;
    }

    public FallbackDeferralOverride copy() {
        return new FallbackDeferralOverride(
                code,
                name,
                durationMinutes,
                createdAt,
                ownerId,
                entityCode,
                expiresAt,
                title,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
