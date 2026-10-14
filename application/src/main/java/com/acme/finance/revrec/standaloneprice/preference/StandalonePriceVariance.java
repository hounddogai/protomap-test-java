package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;

/** One standalone price variance, with what the planners need to act on it. */
public final class StandalonePriceVariance {
    private final String code;
    private final String label;
    private final String channel;
    private final int sequence;
    private final int priority;
    private final int retries;
    private int endsAt;
    private StandalonePriceVarianceStatus status;

    public StandalonePriceVariance(
            String code,
            String label,
            String channel,
            int sequence,
            int priority,
            int retries,
            int endsAt,
            StandalonePriceVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.sequence = sequence;
        this.priority = priority;
        this.retries = retries;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public int getSequence() {
        return sequence;
    }

    public int getPriority() {
        return priority;
    }

    public int getRetries() {
        return retries;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public StandalonePriceVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceVarianceStatus status) {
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

    public boolean canMoveTo(StandalonePriceVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StandalonePriceVarianceStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == StandalonePriceVarianceStatus.COMPLETED || next == StandalonePriceVarianceStatus.CANCELLED;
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

    public void moveTo(StandalonePriceVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price variance", code);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - (double) retries) * 100.0) / 100.0;
    }

    public StandalonePriceVariance copy() {
        return new StandalonePriceVariance(code, label, channel, sequence, priority, retries, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
