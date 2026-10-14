package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.text.Text;

/** One scenario segment, with what the planners need to act on it. */
public final class ScenarioSegment {
    private final String code;
    private final String label;
    private final String glAccount;
    private final String channel;
    private final double rate;
    private ScenarioSegmentStatus status;

    public ScenarioSegment(
            String code,
            String label,
            String glAccount,
            String channel,
            double rate,
            ScenarioSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.channel = channel;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChannel() {
        return channel;
    }

    public double getRate() {
        return rate;
    }

    public ScenarioSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioSegmentStatus status) {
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

    public boolean canMoveTo(ScenarioSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScenarioSegmentStatus.RUNNING;
            }
            case QUEUED -> {
                return next == ScenarioSegmentStatus.RUNNING || next == ScenarioSegmentStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScenarioSegmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario segment", code);
    }

    public double measuredValue() {
        return rate;
    }

    public ScenarioSegment copy() {
        return new ScenarioSegment(code, label, glAccount, channel, rate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
