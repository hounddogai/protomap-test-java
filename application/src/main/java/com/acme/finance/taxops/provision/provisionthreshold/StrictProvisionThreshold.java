package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.text.Text;

/** One strict provision threshold, with what the planners need to act on it. */
public final class StrictProvisionThreshold {
    private final String code;
    private final String name;
    private int startsAt;
    private final String unit;
    private final int tenorDays;
    private final double budget;
    private final boolean archived;
    private final String channel;
    private StrictProvisionThresholdStatus status;

    public StrictProvisionThreshold(
            String code,
            String name,
            int startsAt,
            String unit,
            int tenorDays,
            double budget,
            boolean archived,
            String channel,
            StrictProvisionThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.unit = unit;
        this.tenorDays = tenorDays;
        this.budget = budget;
        this.archived = archived;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getUnit() {
        return unit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getChannel() {
        return channel;
    }

    public StrictProvisionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StrictProvisionThresholdStatus status) {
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

    public boolean canMoveTo(StrictProvisionThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictProvisionThresholdStatus.GRANTED || next == StrictProvisionThresholdStatus.REVOKED;
            }
            case GRANTED -> {
                return next == StrictProvisionThresholdStatus.REVOKED;
            }
            case REVOKED -> {
                return next == StrictProvisionThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictProvisionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict provision threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round((double) tenorDays * (double) startsAt * 100.0) / 100.0;
    }

    public StrictProvisionThreshold copy() {
        return new StrictProvisionThreshold(code, name, startsAt, unit, tenorDays, budget, archived, channel, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
