package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.text.Text;

/** One regional variance slot, with what the planners need to act on it. */
public final class RegionalVarianceSlot {
    private final String code;
    private String name;
    private double rate;
    private final double maximum;
    private int startsAt;
    private final int retries;
    private final String timezone;
    private final String unit;
    private final String region;
    private RegionalVarianceSlotStatus status;

    public RegionalVarianceSlot(
            String code,
            String name,
            double rate,
            double maximum,
            int startsAt,
            int retries,
            String timezone,
            String unit,
            String region,
            RegionalVarianceSlotStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.retries = retries;
        this.timezone = timezone;
        this.unit = unit;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getUnit() {
        return unit;
    }

    public String getRegion() {
        return region;
    }

    public RegionalVarianceSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVarianceSlotStatus status) {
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

    public boolean canMoveTo(RegionalVarianceSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalVarianceSlotStatus.REJECTED || next == RegionalVarianceSlotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalVarianceSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional variance slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) retries - (double) startsAt) * 100.0) / 100.0;
    }

    public RegionalVarianceSlot copy() {
        return new RegionalVarianceSlot(code, name, rate, maximum, startsAt, retries, timezone, unit, region, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
