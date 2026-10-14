package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;

/** A rolling forecast draft. Its code is unique within a tenant. */
public final class RollingForecastDraft {
    private final String code;
    private final String title;
    private final String region;
    private final String externalRef;
    private final String name;
    private final double amount;
    private final int windowDays;
    private int startsAt;
    private final String category;
    private RollingForecastDraftStatus status;

    public RollingForecastDraft(
            String code,
            String title,
            String region,
            String externalRef,
            String name,
            double amount,
            int windowDays,
            int startsAt,
            String category,
            RollingForecastDraftStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.externalRef = externalRef;
        this.name = name;
        this.amount = amount;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCategory() {
        return category;
    }

    public RollingForecastDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RollingForecastDraftStatus status) {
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

    public boolean canMoveTo(RollingForecastDraftStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RollingForecastDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling forecast draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) windowDays * (double) startsAt * 100.0) / 100.0;
    }

    public RollingForecastDraft copy() {
        return new RollingForecastDraft(
                code,
                title,
                region,
                externalRef,
                name,
                amount,
                windowDays,
                startsAt,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
