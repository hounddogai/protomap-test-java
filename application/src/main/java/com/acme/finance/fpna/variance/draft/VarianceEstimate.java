package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;

/** The record of a variance estimate and its current status. */
public final class VarianceEstimate {
    private final String code;
    private final String title;
    private int createdAt;
    private final double fxRate;
    private final String channel;
    private final int sequence;
    private VarianceEstimateStatus status;

    public VarianceEstimate(
            String code,
            String title,
            int createdAt,
            double fxRate,
            String channel,
            int sequence,
            VarianceEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.fxRate = fxRate;
        this.channel = channel;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getChannel() {
        return channel;
    }

    public int getSequence() {
        return sequence;
    }

    public VarianceEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceEstimateStatus status) {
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

    public boolean canMoveTo(VarianceEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == VarianceEstimateStatus.READY;
            }
            case WARMING -> {
                return next == VarianceEstimateStatus.DRAINING || next == VarianceEstimateStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == VarianceEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(VarianceEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round((fxRate - (double) createdAt) * 100.0) / 100.0;
    }

    public VarianceEstimate copy() {
        return new VarianceEstimate(code, title, createdAt, fxRate, channel, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
