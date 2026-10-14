package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;

/** The record of a primary sweep forecast and its current status. */
public final class PrimarySweepForecast {
    private String code;
    private String name;
    private int sequence;
    private final int quantity;
    private final String title;
    private int createdAt;
    private String locale;
    private int capacity;
    private final int limit;
    private final String unit;
    private final int valueDate;
    private PrimarySweepForecastStatus status;

    public PrimarySweepForecast(
            String code,
            String name,
            int sequence,
            int quantity,
            String title,
            int createdAt,
            String locale,
            int capacity,
            int limit,
            String unit,
            int valueDate,
            PrimarySweepForecastStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.quantity = quantity;
        this.title = title;
        this.createdAt = createdAt;
        this.locale = locale;
        this.capacity = capacity;
        this.limit = limit;
        this.unit = unit;
        this.valueDate = valueDate;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getLimit() {
        return limit;
    }

    public String getUnit() {
        return unit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PrimarySweepForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySweepForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimarySweepForecastStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimarySweepForecastStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimarySweepForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary sweep forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary sweep forecast", code);
    }

    public double weightedValue() {
        return Math.round(((double) limit - (double) valueDate) * 100.0) / 100.0;
    }

    public PrimarySweepForecast copy() {
        return new PrimarySweepForecast(
                code,
                name,
                sequence,
                quantity,
                title,
                createdAt,
                locale,
                capacity,
                limit,
                unit,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
