package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.text.Text;

/** One rolling driver request, with what the planners need to act on it. */
public final class RollingDriverRequest {
    private final String code;
    private final String title;
    private final double threshold;
    private final int capacity;
    private int endsAt;
    private final int windowDays;
    private final String channel;
    private final String category;
    private final int createdAt;
    private final String phone;
    private RollingDriverRequestStatus status;

    public RollingDriverRequest(
            String code,
            String title,
            double threshold,
            int capacity,
            int endsAt,
            int windowDays,
            String channel,
            String category,
            int createdAt,
            String phone,
            RollingDriverRequestStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.capacity = capacity;
        this.endsAt = endsAt;
        this.windowDays = windowDays;
        this.channel = channel;
        this.category = category;
        this.createdAt = createdAt;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getChannel() {
        return channel;
    }

    public String getCategory() {
        return category;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public RollingDriverRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDriverRequestStatus status) {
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

    public boolean canMoveTo(RollingDriverRequestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RollingDriverRequestStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RollingDriverRequestStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingDriverRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling driver request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) windowDays - (double) endsAt) * 100.0) / 100.0;
    }

    public RollingDriverRequest copy() {
        return new RollingDriverRequest(
                code,
                title,
                threshold,
                capacity,
                endsAt,
                windowDays,
                channel,
                category,
                createdAt,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
