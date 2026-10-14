package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;

/** A remeasurement notice as the remeasurement team keeps it. */
public final class RemeasurementNotice {
    private String code;
    private String name;
    private final double floorValue;
    private String channel;
    private int expiresAt;
    private final double score;
    private RemeasurementNoticeStatus status;

    public RemeasurementNotice(
            String code,
            String name,
            double floorValue,
            String channel,
            int expiresAt,
            double score,
            RemeasurementNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.channel = channel;
        this.expiresAt = expiresAt;
        this.score = score;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getScore() {
        return score;
    }

    public RemeasurementNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementNoticeStatus status) {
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

    public boolean canMoveTo(RemeasurementNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RemeasurementNoticeStatus.DRAINING || next == RemeasurementNoticeStatus.STOPPED;
            }
            case READY -> {
                return next == RemeasurementNoticeStatus.DRAINING || next == RemeasurementNoticeStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RemeasurementNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round((score - floorValue) * 100.0) / 100.0;
    }

    public RemeasurementNotice copy() {
        return new RemeasurementNotice(code, name, floorValue, channel, expiresAt, score, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
