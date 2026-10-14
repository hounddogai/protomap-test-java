package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;

/** A exposure plan as the exposure team keeps it. */
public final class ExposurePlan {
    private final String code;
    private String title;
    private final int graceDays;
    private String channel;
    private final String name;
    private final double discount;
    private int updatedAt;
    private final String region;
    private final String currency;
    private final double amount;
    private ExposurePlanStatus status;

    public ExposurePlan(
            String code,
            String title,
            int graceDays,
            String channel,
            String name,
            double discount,
            int updatedAt,
            String region,
            String currency,
            double amount,
            ExposurePlanStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.channel = channel;
        this.name = name;
        this.discount = discount;
        this.updatedAt = updatedAt;
        this.region = region;
        this.currency = currency;
        this.amount = amount;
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

    public int getGraceDays() {
        return graceDays;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getRegion() {
        return region;
    }

    public String getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }

    public ExposurePlanStatus getStatus() {
        return status;
    }

    public void setStatus(ExposurePlanStatus status) {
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

    public boolean canMoveTo(ExposurePlanStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ExposurePlanStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ExposurePlanStatus.IN_PROGRESS || next == ExposurePlanStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(ExposurePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(((double) graceDays + amount) * 100.0) / 100.0;
    }

    public ExposurePlan copy() {
        return new ExposurePlan(
                code,
                title,
                graceDays,
                channel,
                name,
                discount,
                updatedAt,
                region,
                currency,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
