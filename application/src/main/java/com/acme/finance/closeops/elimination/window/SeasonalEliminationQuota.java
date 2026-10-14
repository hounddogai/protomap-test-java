package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;

/** A seasonal elimination quota as the elimination team keeps it. */
public final class SeasonalEliminationQuota {
    private final String code;
    private final String name;
    private final String ownerId;
    private final boolean approved;
    private final String timezone;
    private final String unit;
    private final String title;
    private int version;
    private final String phone;
    private final double floorValue;
    private SeasonalEliminationQuotaStatus status;

    public SeasonalEliminationQuota(
            String code,
            String name,
            String ownerId,
            boolean approved,
            String timezone,
            String unit,
            String title,
            int version,
            String phone,
            double floorValue,
            SeasonalEliminationQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.approved = approved;
        this.timezone = timezone;
        this.unit = unit;
        this.title = title;
        this.version = version;
        this.phone = phone;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getUnit() {
        return unit;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getPhone() {
        return phone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public SeasonalEliminationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalEliminationQuotaStatus status) {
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

    public boolean canMoveTo(SeasonalEliminationQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalEliminationQuotaStatus.SCHEDULED || next == SeasonalEliminationQuotaStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalEliminationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal elimination quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) version * floorValue * 100.0) / 100.0;
    }

    public SeasonalEliminationQuota copy() {
        return new SeasonalEliminationQuota(
                code,
                name,
                ownerId,
                approved,
                timezone,
                unit,
                title,
                version,
                phone,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
