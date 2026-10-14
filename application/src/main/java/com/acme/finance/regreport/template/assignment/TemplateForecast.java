package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;

/** A template forecast as the template team keeps it. */
public final class TemplateForecast {
    private String code;
    private String name;
    private final double minimum;
    private final String ownerId;
    private int expiresAt;
    private double floorValue;
    private final boolean approved;
    private String source;
    private final int bookingDate;
    private final int windowDays;
    private TemplateForecastStatus status;

    public TemplateForecast(
            String code,
            String name,
            double minimum,
            String ownerId,
            int expiresAt,
            double floorValue,
            boolean approved,
            String source,
            int bookingDate,
            int windowDays,
            TemplateForecastStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.floorValue = floorValue;
        this.approved = approved;
        this.source = source;
        this.bookingDate = bookingDate;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public TemplateForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TemplateForecastStatus.ACTIVE;
            }
            case PENDING -> {
                return next == TemplateForecastStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == TemplateForecastStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template forecast", code);
    }

    public double adjustedValue() {
        return Math.round((floorValue + minimum) * 100.0) / 100.0;
    }

    public TemplateForecast copy() {
        return new TemplateForecast(
                code,
                name,
                minimum,
                ownerId,
                expiresAt,
                floorValue,
                approved,
                source,
                bookingDate,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
