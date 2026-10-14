package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;

/** One tiered performance obligation exception, with what the planners need to act on it. */
public final class TieredPerformanceObligationException {
    private final String code;
    private final String name;
    private int capacity;
    private String channel;
    private final boolean visible;
    private String locale;
    private double interestRate;
    private int durationMinutes;
    private final double exposure;
    private TieredPerformanceObligationExceptionStatus status;

    public TieredPerformanceObligationException(
            String code,
            String name,
            int capacity,
            String channel,
            boolean visible,
            String locale,
            double interestRate,
            int durationMinutes,
            double exposure,
            TieredPerformanceObligationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.channel = channel;
        this.visible = visible;
        this.locale = locale;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getExposure() {
        return exposure;
    }

    public TieredPerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPerformanceObligationExceptionStatus status) {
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

    public boolean canMoveTo(TieredPerformanceObligationExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredPerformanceObligationExceptionStatus.SUSPENDED || next == TieredPerformanceObligationExceptionStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TieredPerformanceObligationExceptionStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == TieredPerformanceObligationExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredPerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((exposure + (double) durationMinutes) * 100.0) / 100.0;
    }

    public TieredPerformanceObligationException copy() {
        return new TieredPerformanceObligationException(
                code,
                name,
                capacity,
                channel,
                visible,
                locale,
                interestRate,
                durationMinutes,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
