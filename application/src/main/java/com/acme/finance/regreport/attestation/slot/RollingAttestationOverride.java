package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;

/** A rolling attestation override. Its code is unique within a tenant. */
public final class RollingAttestationOverride {
    private final String code;
    private String name;
    private int updatedAt;
    private final String summary;
    private final String timezone;
    private final boolean active;
    private final String ownerId;
    private final String costCenter;
    private final int createdAt;
    private final boolean archived;
    private double cost;
    private RollingAttestationOverrideStatus status;

    public RollingAttestationOverride(
            String code,
            String name,
            int updatedAt,
            String summary,
            String timezone,
            boolean active,
            String ownerId,
            String costCenter,
            int createdAt,
            boolean archived,
            double cost,
            RollingAttestationOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.summary = summary;
        this.timezone = timezone;
        this.active = active;
        this.ownerId = ownerId;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.archived = archived;
        this.cost = cost;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isActive() {
        return active;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public RollingAttestationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RollingAttestationOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingAttestationOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RollingAttestationOverrideStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == RollingAttestationOverrideStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingAttestationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling attestation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) updatedAt - cost) * 100.0) / 100.0;
    }

    public RollingAttestationOverride copy() {
        return new RollingAttestationOverride(
                code,
                name,
                updatedAt,
                summary,
                timezone,
                active,
                ownerId,
                costCenter,
                createdAt,
                archived,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
