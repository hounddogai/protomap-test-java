package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;

/** A legacy tax return window as the tax return team keeps it. */
public final class LegacyTaxReturnWindow {
    private final String code;
    private final String name;
    private String segment;
    private final String timezone;
    private int windowDays;
    private int startsAt;
    private final boolean pinned;
    private final int createdAt;
    private final String counterparty;
    private final String glAccount;
    private LegacyTaxReturnWindowStatus status;

    public LegacyTaxReturnWindow(
            String code,
            String name,
            String segment,
            String timezone,
            int windowDays,
            int startsAt,
            boolean pinned,
            int createdAt,
            String counterparty,
            String glAccount,
            LegacyTaxReturnWindowStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.timezone = timezone;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public LegacyTaxReturnWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyTaxReturnWindowStatus status) {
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

    public boolean canMoveTo(LegacyTaxReturnWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LegacyTaxReturnWindowStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == LegacyTaxReturnWindowStatus.CANCELLED;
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

    public void moveTo(LegacyTaxReturnWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy tax return window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy tax return window", code);
    }

    public double weightedVolume() {
        return Math.round(((double) createdAt - (double) windowDays) * 100.0) / 100.0;
    }

    public LegacyTaxReturnWindow copy() {
        return new LegacyTaxReturnWindow(
                code,
                name,
                segment,
                timezone,
                windowDays,
                startsAt,
                pinned,
                createdAt,
                counterparty,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
