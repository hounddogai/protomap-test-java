package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit forecast and its current status. */
public final class SpendLimitForecast {
    private String code;
    private String label;
    private final int batchSize;
    private final int windowDays;
    private int expiresAt;
    private final int valueDate;
    private final double maximum;
    private final String category;
    private SpendLimitForecastStatus status;

    public SpendLimitForecast(
            String code,
            String label,
            int batchSize,
            int windowDays,
            int expiresAt,
            int valueDate,
            double maximum,
            String category,
            SpendLimitForecastStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.maximum = maximum;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCategory() {
        return category;
    }

    public SpendLimitForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitForecastStatus status) {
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

    public boolean canMoveTo(SpendLimitForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SpendLimitForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round((double) expiresAt * (double) batchSize * 100.0) / 100.0;
    }

    public SpendLimitForecast copy() {
        return new SpendLimitForecast(
                code,
                label,
                batchSize,
                windowDays,
                expiresAt,
                valueDate,
                maximum,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
