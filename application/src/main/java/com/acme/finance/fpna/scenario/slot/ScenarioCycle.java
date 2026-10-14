package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;

/** The record of a scenario cycle and its current status. */
public final class ScenarioCycle {
    private final String code;
    private final String name;
    private final int graceDays;
    private final int priority;
    private final int valueDate;
    private int startsAt;
    private final int bookingDate;
    private final String category;
    private final boolean active;
    private ScenarioCycleStatus status;

    public ScenarioCycle(
            String code,
            String name,
            int graceDays,
            int priority,
            int valueDate,
            int startsAt,
            int bookingDate,
            String category,
            boolean active,
            ScenarioCycleStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.priority = priority;
        this.valueDate = valueDate;
        this.startsAt = startsAt;
        this.bookingDate = bookingDate;
        this.category = category;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getPriority() {
        return priority;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCategory() {
        return category;
    }

    public boolean isActive() {
        return active;
    }

    public ScenarioCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) bookingDate - (double) priority) * 100.0) / 100.0;
    }

    public ScenarioCycle copy() {
        return new ScenarioCycle(
                code,
                name,
                graceDays,
                priority,
                valueDate,
                startsAt,
                bookingDate,
                category,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
