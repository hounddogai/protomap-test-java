package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.text.Text;

/** A strict covenant threshold as the covenant team keeps it. */
public final class StrictCovenantThreshold {
    private String code;
    private String name;
    private String channel;
    private int endsAt;
    private String source;
    private StrictCovenantThresholdStatus status;

    public StrictCovenantThreshold(
            String code,
            String name,
            String channel,
            int endsAt,
            String source,
            StrictCovenantThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.endsAt = endsAt;
        this.source = source;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public StrictCovenantThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCovenantThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictCovenantThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictCovenantThresholdStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictCovenantThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict covenant threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public StrictCovenantThreshold copy() {
        return new StrictCovenantThreshold(code, name, channel, endsAt, source, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
