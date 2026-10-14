package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.text.Text;

/** The record of a global deferral score and its current status. */
public final class GlobalDeferralScore {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final String channel;
    private final int batchSize;
    private final double score;
    private final double floorValue;
    private GlobalDeferralScoreStatus status;

    public GlobalDeferralScore(
            String code,
            String label,
            int durationMinutes,
            String channel,
            int batchSize,
            double score,
            double floorValue,
            GlobalDeferralScoreStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.channel = channel;
        this.batchSize = batchSize;
        this.score = score;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChannel() {
        return channel;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getScore() {
        return score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public GlobalDeferralScoreStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDeferralScoreStatus status) {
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

    public boolean canMoveTo(GlobalDeferralScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalDeferralScoreStatus.CLOSED;
            }
            case PENDING -> {
                return next == GlobalDeferralScoreStatus.ACTIVE || next == GlobalDeferralScoreStatus.SUSPENDED;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalDeferralScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global deferral score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes - (double) batchSize) * 100.0) / 100.0;
    }

    public GlobalDeferralScore copy() {
        return new GlobalDeferralScore(code, label, durationMinutes, channel, batchSize, score, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
