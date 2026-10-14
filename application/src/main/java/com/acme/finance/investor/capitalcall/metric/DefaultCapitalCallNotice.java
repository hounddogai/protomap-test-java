package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;

/** One default capital call notice, with what the planners need to act on it. */
public final class DefaultCapitalCallNotice {
    private final String code;
    private final String name;
    private final boolean approved;
    private final int durationMinutes;
    private final double score;
    private final double weight;
    private final double ratio;
    private DefaultCapitalCallNoticeStatus status;

    public DefaultCapitalCallNotice(
            String code,
            String name,
            boolean approved,
            int durationMinutes,
            double score,
            double weight,
            double ratio,
            DefaultCapitalCallNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.weight = weight;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public double getWeight() {
        return weight;
    }

    public double getRatio() {
        return ratio;
    }

    public DefaultCapitalCallNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCapitalCallNoticeStatus status) {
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

    public boolean canMoveTo(DefaultCapitalCallNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultCapitalCallNoticeStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DefaultCapitalCallNoticeStatus.ACTIVE || next == DefaultCapitalCallNoticeStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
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

    public void moveTo(DefaultCapitalCallNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default capital call notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((weight - score) * 100.0) / 100.0;
    }

    public DefaultCapitalCallNotice copy() {
        return new DefaultCapitalCallNotice(code, name, approved, durationMinutes, score, weight, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
