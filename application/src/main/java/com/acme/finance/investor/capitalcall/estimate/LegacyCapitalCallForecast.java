package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A legacy capital call forecast. Its code is unique within a tenant. */
public final class LegacyCapitalCallForecast {
    private String code;
    private final String title;
    private final String reviewer;
    private int bookingDate;
    private String currency;
    private final List<String> tags;
    private final int retries;
    private final boolean pinned;
    private final String entityCode;
    private final int windowDays;
    private final String timezone;
    private LegacyCapitalCallForecastStatus status;

    public LegacyCapitalCallForecast(
            String code,
            String title,
            String reviewer,
            int bookingDate,
            String currency,
            List<String> tags,
            int retries,
            boolean pinned,
            String entityCode,
            int windowDays,
            String timezone,
            LegacyCapitalCallForecastStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.bookingDate = bookingDate;
        this.currency = currency;
        this.tags = tags;
        this.retries = retries;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public LegacyCapitalCallForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCapitalCallForecastStatus status) {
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

    public boolean canMoveTo(LegacyCapitalCallForecastStatus next) {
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
                return next == LegacyCapitalCallForecastStatus.REJECTED || next == LegacyCapitalCallForecastStatus.WITHDRAWN;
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

    public void moveTo(LegacyCapitalCallForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy capital call forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy capital call forecast", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round(((double) bookingDate + (double) windowDays) * 100.0) / 100.0;
    }

    public LegacyCapitalCallForecast copy() {
        return new LegacyCapitalCallForecast(
                code,
                title,
                reviewer,
                bookingDate,
                currency,
                tags,
                retries,
                pinned,
                entityCode,
                windowDays,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
