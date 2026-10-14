package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;

/** A legacy accrual adjustment as the accrual team keeps it. */
public final class LegacyAccrualAdjustment {
    private final String code;
    private String title;
    private String name;
    private double fxRate;
    private final double cost;
    private String summary;
    private final String country;
    private final double exposure;
    private final boolean pinned;
    private int endsAt;
    private final String timezone;
    private LegacyAccrualAdjustmentStatus status;

    public LegacyAccrualAdjustment(
            String code,
            String title,
            String name,
            double fxRate,
            double cost,
            String summary,
            String country,
            double exposure,
            boolean pinned,
            int endsAt,
            String timezone,
            LegacyAccrualAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.fxRate = fxRate;
        this.cost = cost;
        this.summary = summary;
        this.country = country;
        this.exposure = exposure;
        this.pinned = pinned;
        this.endsAt = endsAt;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public LegacyAccrualAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAccrualAdjustmentStatus status) {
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

    public boolean canMoveTo(LegacyAccrualAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyAccrualAdjustmentStatus.GRANTED || next == LegacyAccrualAdjustmentStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LegacyAccrualAdjustmentStatus.REVOKED || next == LegacyAccrualAdjustmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyAccrualAdjustmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAccrualAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy accrual adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy accrual adjustment", code);
    }

    public double weightedValue() {
        return Math.round((cost - fxRate) * 100.0) / 100.0;
    }

    public LegacyAccrualAdjustment copy() {
        return new LegacyAccrualAdjustment(
                code,
                title,
                name,
                fxRate,
                cost,
                summary,
                country,
                exposure,
                pinned,
                endsAt,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
