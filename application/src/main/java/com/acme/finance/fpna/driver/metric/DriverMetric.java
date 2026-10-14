package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;

/** One driver metric, with what the planners need to act on it. */
public final class DriverMetric {
    private final String code;
    private String title;
    private final double discount;
    private final double principal;
    private int endsAt;
    private final double ceiling;
    private final double threshold;
    private final double exposure;
    private final double rate;
    private final int limit;
    private DriverMetricStatus status;

    public DriverMetric(
            String code,
            String title,
            double discount,
            double principal,
            int endsAt,
            double ceiling,
            double threshold,
            double exposure,
            double rate,
            int limit,
            DriverMetricStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.principal = principal;
        this.endsAt = endsAt;
        this.ceiling = ceiling;
        this.threshold = threshold;
        this.exposure = exposure;
        this.rate = rate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRate() {
        return rate;
    }

    public int getLimit() {
        return limit;
    }

    public DriverMetricStatus getStatus() {
        return status;
    }

    public void setStatus(DriverMetricStatus status) {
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

    public boolean canMoveTo(DriverMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DriverMetricStatus.ACTIVE || next == DriverMetricStatus.CLOSED;
            }
            case PENDING -> {
                return next == DriverMetricStatus.ACTIVE || next == DriverMetricStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DriverMetricStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DriverMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((principal + ceiling) * 100.0) / 100.0;
    }

    public DriverMetric copy() {
        return new DriverMetric(
                code,
                title,
                discount,
                principal,
                endsAt,
                ceiling,
                threshold,
                exposure,
                rate,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
