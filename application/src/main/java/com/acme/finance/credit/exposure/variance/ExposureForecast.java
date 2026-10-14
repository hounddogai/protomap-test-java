package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a exposure forecast and its current status. */
public final class ExposureForecast {
    private final String code;
    private String name;
    private final List<String> tags;
    private int bookingDate;
    private final int graceDays;
    private ExposureForecastStatus status;

    public ExposureForecast(
            String code,
            String name,
            List<String> tags,
            int bookingDate,
            int graceDays,
            ExposureForecastStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.bookingDate = bookingDate;
        this.graceDays = graceDays;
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

    public List<String> getTags() {
        return tags;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public ExposureForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ExposureForecastStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ExposureForecastStatus.DRAINING || next == ExposureForecastStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ExposureForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ExposureForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays + (double) bookingDate) * 100.0) / 100.0;
    }

    public ExposureForecast copy() {
        return new ExposureForecast(code, name, tags, bookingDate, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
