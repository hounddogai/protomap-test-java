package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.text.Text;

/** A standalone price metric as the standalone price team keeps it. */
public final class StandalonePriceMetric {
    private final String code;
    private final String title;
    private final int limit;
    private final double weight;
    private int updatedAt;
    private final String locale;
    private final String region;
    private StandalonePriceMetricStatus status;

    public StandalonePriceMetric(
            String code,
            String title,
            int limit,
            double weight,
            int updatedAt,
            String locale,
            String region,
            StandalonePriceMetricStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.weight = weight;
        this.updatedAt = updatedAt;
        this.locale = locale;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public double getWeight() {
        return weight;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public StandalonePriceMetricStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceMetricStatus status) {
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

    public boolean canMoveTo(StandalonePriceMetricStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StandalonePriceMetricStatus.WARMING || next == StandalonePriceMetricStatus.STOPPED;
            }
            case WARMING -> {
                return next == StandalonePriceMetricStatus.READY || next == StandalonePriceMetricStatus.STOPPED;
            }
            case READY -> {
                return next == StandalonePriceMetricStatus.DRAINING || next == StandalonePriceMetricStatus.STOPPED;
            }
            case DRAINING -> {
                return next == StandalonePriceMetricStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round((weight + (double) updatedAt) * 100.0) / 100.0;
    }

    public StandalonePriceMetric copy() {
        return new StandalonePriceMetric(code, title, limit, weight, updatedAt, locale, region, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
