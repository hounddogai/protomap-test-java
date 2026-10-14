package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;

/** A schedule rollup. Its code is unique within a tenant. */
public final class ScheduleRollup {
    private final String code;
    private final String name;
    private final String country;
    private final String segment;
    private int startsAt;
    private final String ownerId;
    private final String fiscalPeriod;
    private final int bookingDate;
    private final int expiresAt;
    private final int durationMinutes;
    private final String costCenter;
    private ScheduleRollupStatus status;

    public ScheduleRollup(
            String code,
            String name,
            String country,
            String segment,
            int startsAt,
            String ownerId,
            String fiscalPeriod,
            int bookingDate,
            int expiresAt,
            int durationMinutes,
            String costCenter,
            ScheduleRollupStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.segment = segment;
        this.startsAt = startsAt;
        this.ownerId = ownerId;
        this.fiscalPeriod = fiscalPeriod;
        this.bookingDate = bookingDate;
        this.expiresAt = expiresAt;
        this.durationMinutes = durationMinutes;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getSegment() {
        return segment;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ScheduleRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleRollupStatus status) {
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

    public boolean canMoveTo(ScheduleRollupStatus next) {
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
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduleRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "schedule rollup", code);
    }

    public double projectedVolume() {
        return Math.round(((double) startsAt - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ScheduleRollup copy() {
        return new ScheduleRollup(
                code,
                name,
                country,
                segment,
                startsAt,
                ownerId,
                fiscalPeriod,
                bookingDate,
                expiresAt,
                durationMinutes,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
