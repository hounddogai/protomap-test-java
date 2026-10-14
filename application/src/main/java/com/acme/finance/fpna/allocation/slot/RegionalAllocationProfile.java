package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;

/** The record of a regional allocation profile and its current status. */
public final class RegionalAllocationProfile {
    private final String code;
    private String name;
    private final double rate;
    private int startsAt;
    private final double maximum;
    private final double floorValue;
    private final int priority;
    private final double budget;
    private final int retries;
    private final String glAccount;
    private final double score;
    private RegionalAllocationProfileStatus status;

    public RegionalAllocationProfile(
            String code,
            String name,
            double rate,
            int startsAt,
            double maximum,
            double floorValue,
            int priority,
            double budget,
            int retries,
            String glAccount,
            double score,
            RegionalAllocationProfileStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.startsAt = startsAt;
        this.maximum = maximum;
        this.floorValue = floorValue;
        this.priority = priority;
        this.budget = budget;
        this.retries = retries;
        this.glAccount = glAccount;
        this.score = score;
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

    public double getRate() {
        return rate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getPriority() {
        return priority;
    }

    public double getBudget() {
        return budget;
    }

    public int getRetries() {
        return retries;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public RegionalAllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationProfileStatus status) {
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

    public boolean canMoveTo(RegionalAllocationProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RegionalAllocationProfileStatus.COMPLETED || next == RegionalAllocationProfileStatus.CANCELLED;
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

    public void moveTo(RegionalAllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - floorValue) * 100.0) / 100.0;
    }

    public RegionalAllocationProfile copy() {
        return new RegionalAllocationProfile(
                code,
                name,
                rate,
                startsAt,
                maximum,
                floorValue,
                priority,
                budget,
                retries,
                glAccount,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
