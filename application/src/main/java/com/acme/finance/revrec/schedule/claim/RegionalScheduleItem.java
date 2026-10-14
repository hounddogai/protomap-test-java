package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.text.Text;

/** One regional schedule item, with what the planners need to act on it. */
public final class RegionalScheduleItem {
    private final String code;
    private final String label;
    private final String glAccount;
    private String region;
    private double cost;
    private final double interestRate;
    private final String name;
    private int expiresAt;
    private final double threshold;
    private final int durationMinutes;
    private RegionalScheduleItemStatus status;

    public RegionalScheduleItem(
            String code,
            String label,
            String glAccount,
            String region,
            double cost,
            double interestRate,
            String name,
            int expiresAt,
            double threshold,
            int durationMinutes,
            RegionalScheduleItemStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.region = region;
        this.cost = cost;
        this.interestRate = interestRate;
        this.name = name;
        this.expiresAt = expiresAt;
        this.threshold = threshold;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public RegionalScheduleItemStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScheduleItemStatus status) {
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

    public boolean canMoveTo(RegionalScheduleItemStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalScheduleItemStatus.SCHEDULED || next == RegionalScheduleItemStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RegionalScheduleItemStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(RegionalScheduleItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional schedule item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round((interestRate + threshold) * 100.0) / 100.0;
    }

    public RegionalScheduleItem copy() {
        return new RegionalScheduleItem(
                code,
                label,
                glAccount,
                region,
                cost,
                interestRate,
                name,
                expiresAt,
                threshold,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
