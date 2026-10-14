package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One pending forecast estimate, with what the planners need to act on it. */
public final class PendingForecastEstimate {
    private final String code;
    private final String title;
    private final String name;
    private final List<String> tags;
    private final String locale;
    private final int bookingDate;
    private final double floorValue;
    private final double exposure;
    private final String reviewer;
    private final String country;
    private PendingForecastEstimateStatus status;

    public PendingForecastEstimate(
            String code,
            String title,
            String name,
            List<String> tags,
            String locale,
            int bookingDate,
            double floorValue,
            double exposure,
            String reviewer,
            String country,
            PendingForecastEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.tags = tags;
        this.locale = locale;
        this.bookingDate = bookingDate;
        this.floorValue = floorValue;
        this.exposure = exposure;
        this.reviewer = reviewer;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLocale() {
        return locale;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getExposure() {
        return exposure;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCountry() {
        return country;
    }

    public PendingForecastEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingForecastEstimateStatus status) {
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

    public boolean canMoveTo(PendingForecastEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingForecastEstimateStatus.REVOKED || next == PendingForecastEstimateStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == PendingForecastEstimateStatus.EXPIRED;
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

    public void moveTo(PendingForecastEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending forecast estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round(((double) bookingDate + exposure) * 100.0) / 100.0;
    }

    public PendingForecastEstimate copy() {
        return new PendingForecastEstimate(
                code,
                title,
                name,
                tags,
                locale,
                bookingDate,
                floorValue,
                exposure,
                reviewer,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
