package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;

/** A global performance obligation exception as the performance obligation team keeps it. */
public final class GlobalPerformanceObligationException {
    private String code;
    private final String name;
    private final int durationMinutes;
    private final boolean archived;
    private final String title;
    private int capacity;
    private final double taxRate;
    private final double discount;
    private String channel;
    private GlobalPerformanceObligationExceptionStatus status;

    public GlobalPerformanceObligationException(
            String code,
            String name,
            int durationMinutes,
            boolean archived,
            String title,
            int capacity,
            double taxRate,
            double discount,
            String channel,
            GlobalPerformanceObligationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.title = title;
        this.capacity = capacity;
        this.taxRate = taxRate;
        this.discount = discount;
        this.channel = channel;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public GlobalPerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPerformanceObligationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPerformanceObligationExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalPerformanceObligationExceptionStatus.FAILED;
            }
            case QUEUED -> {
                return next == GlobalPerformanceObligationExceptionStatus.RUNNING;
            }
            case RUNNING -> {
                return next == GlobalPerformanceObligationExceptionStatus.DONE || next == GlobalPerformanceObligationExceptionStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalPerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) capacity - discount) * 100.0) / 100.0;
    }

    public GlobalPerformanceObligationException copy() {
        return new GlobalPerformanceObligationException(
                code,
                name,
                durationMinutes,
                archived,
                title,
                capacity,
                taxRate,
                discount,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
