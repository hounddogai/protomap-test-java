package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a nexus summary and its current status. */
public final class NexusSummary {
    private final String code;
    private String name;
    private int limit;
    private final int bookingDate;
    private String description;
    private final String glAccount;
    private int attempts;
    private int startsAt;
    private final String fiscalPeriod;
    private final int graceDays;
    private final double floorValue;
    private NexusSummaryStatus status;

    public NexusSummary(
            String code,
            String name,
            int limit,
            int bookingDate,
            String description,
            String glAccount,
            int attempts,
            int startsAt,
            String fiscalPeriod,
            int graceDays,
            double floorValue,
            NexusSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.bookingDate = bookingDate;
        this.description = description;
        this.glAccount = glAccount;
        this.attempts = attempts;
        this.startsAt = startsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public NexusSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(NexusSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == NexusSummaryStatus.RUNNING || next == NexusSummaryStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "nexus summary", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) bookingDate - (double) startsAt) * 100.0) / 100.0;
    }

    public NexusSummary copy() {
        return new NexusSummary(
                code,
                name,
                limit,
                bookingDate,
                description,
                glAccount,
                attempts,
                startsAt,
                fiscalPeriod,
                graceDays,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
