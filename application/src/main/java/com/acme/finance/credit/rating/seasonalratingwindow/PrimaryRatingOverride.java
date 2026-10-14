package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;

/** One primary rating override, with what the planners need to act on it. */
public final class PrimaryRatingOverride {
    private String code;
    private String name;
    private String glAccount;
    private int retries;
    private int durationMinutes;
    private final String segment;
    private final String notes;
    private int tenorDays;
    private final double cost;
    private final String region;
    private final boolean visible;
    private PrimaryRatingOverrideStatus status;

    public PrimaryRatingOverride(
            String code,
            String name,
            String glAccount,
            int retries,
            int durationMinutes,
            String segment,
            String notes,
            int tenorDays,
            double cost,
            String region,
            boolean visible,
            PrimaryRatingOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.retries = retries;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.notes = notes;
        this.tenorDays = tenorDays;
        this.cost = cost;
        this.region = region;
        this.visible = visible;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public String getNotes() {
        return notes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getCost() {
        return cost;
    }

    public String getRegion() {
        return region;
    }

    public boolean isVisible() {
        return visible;
    }

    public PrimaryRatingOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRatingOverrideStatus status) {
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

    public boolean canMoveTo(PrimaryRatingOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryRatingOverrideStatus.GRANTED;
            }
            case GRANTED -> {
                return next == PrimaryRatingOverrideStatus.REVOKED || next == PrimaryRatingOverrideStatus.EXPIRED;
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

    public void moveTo(PrimaryRatingOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary rating override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((double) retries * (double) durationMinutes * 100.0) / 100.0;
    }

    public PrimaryRatingOverride copy() {
        return new PrimaryRatingOverride(
                code,
                name,
                glAccount,
                retries,
                durationMinutes,
                segment,
                notes,
                tenorDays,
                cost,
                region,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
