package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.text.Text;

/** One fund estimate, with what the planners need to act on it. */
public final class FundEstimate {
    private final String code;
    private final String name;
    private final int priority;
    private final String channel;
    private int updatedAt;
    private FundEstimateStatus status;

    public FundEstimate(
            String code,
            String name,
            int priority,
            String channel,
            int updatedAt,
            FundEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.channel = channel;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getChannel() {
        return channel;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public FundEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(FundEstimateStatus status) {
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

    public boolean canMoveTo(FundEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FundEstimateStatus.RUNNING || next == FundEstimateStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FundEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FundEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt + (double) priority) * 100.0) / 100.0;
    }

    public FundEstimate copy() {
        return new FundEstimate(code, name, priority, channel, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
