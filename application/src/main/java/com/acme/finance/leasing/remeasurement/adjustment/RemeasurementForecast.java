package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement forecast and its current status. */
public final class RemeasurementForecast {
    private final String code;
    private final String title;
    private final String region;
    private final String summary;
    private final double rate;
    private final String ownerId;
    private final String source;
    private final String externalRef;
    private final double approvalLimit;
    private final double margin;
    private final int bookingDate;
    private RemeasurementForecastStatus status;

    public RemeasurementForecast(
            String code,
            String title,
            String region,
            String summary,
            double rate,
            String ownerId,
            String source,
            String externalRef,
            double approvalLimit,
            double margin,
            int bookingDate,
            RemeasurementForecastStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.summary = summary;
        this.rate = rate;
        this.ownerId = ownerId;
        this.source = source;
        this.externalRef = externalRef;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.bookingDate = bookingDate;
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

    public String getSummary() {
        return summary;
    }

    public double getRate() {
        return rate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RemeasurementForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementForecastStatus status) {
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

    public boolean canMoveTo(RemeasurementForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RemeasurementForecastStatus.DRAINING || next == RemeasurementForecastStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round((rate + approvalLimit) * 100.0) / 100.0;
    }

    public RemeasurementForecast copy() {
        return new RemeasurementForecast(
                code,
                title,
                region,
                summary,
                rate,
                ownerId,
                source,
                externalRef,
                approvalLimit,
                margin,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
