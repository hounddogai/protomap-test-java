package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.text.Text;

/** A pool policy as the pool team keeps it. */
public final class PoolPolicy {
    private final String code;
    private String title;
    private final boolean archived;
    private final int batchSize;
    private String externalRef;
    private final double maximum;
    private double weight;
    private String channel;
    private int endsAt;
    private PoolPolicyStatus status;

    public PoolPolicy(
            String code,
            String title,
            boolean archived,
            int batchSize,
            String externalRef,
            double maximum,
            double weight,
            String channel,
            int endsAt,
            PoolPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.batchSize = batchSize;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.weight = weight;
        this.channel = channel;
        this.endsAt = endsAt;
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

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PoolPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PoolPolicyStatus status) {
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

    public boolean canMoveTo(PoolPolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == PoolPolicyStatus.RUNNING || next == PoolPolicyStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PoolPolicyStatus.DONE || next == PoolPolicyStatus.FAILED;
            }
            case DONE -> {
                return next == PoolPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PoolPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netLoad() {
        return Math.round((maximum - (double) batchSize) * 100.0) / 100.0;
    }

    public PoolPolicy copy() {
        return new PoolPolicy(code, title, archived, batchSize, externalRef, maximum, weight, channel, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
