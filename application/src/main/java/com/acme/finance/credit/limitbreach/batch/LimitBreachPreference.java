package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.text.Text;

/** One limit breach preference, with what the planners need to act on it. */
public final class LimitBreachPreference {
    private String code;
    private String name;
    private final int priority;
    private int startsAt;
    private final double discount;
    private String channel;
    private LimitBreachPreferenceStatus status;

    public LimitBreachPreference(
            String code,
            String name,
            int priority,
            int startsAt,
            double discount,
            String channel,
            LimitBreachPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.startsAt = startsAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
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

    public LimitBreachPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachPreferenceStatus status) {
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

    public boolean canMoveTo(LimitBreachPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LimitBreachPreferenceStatus.COMPLETED || next == LimitBreachPreferenceStatus.CANCELLED;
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

    public void moveTo(LimitBreachPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "limit breach preference", code);
    }

    public double weightedValue() {
        return Math.round(((double) priority + (double) startsAt) * 100.0) / 100.0;
    }

    public LimitBreachPreference copy() {
        return new LimitBreachPreference(code, name, priority, startsAt, discount, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
