package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit baseline and its current status. */
public final class SpendLimitBaseline {
    private final String code;
    private final String name;
    private final boolean active;
    private final int tenorDays;
    private final double score;
    private int startsAt;
    private SpendLimitBaselineStatus status;

    public SpendLimitBaseline(
            String code,
            String name,
            boolean active,
            int tenorDays,
            double score,
            int startsAt,
            SpendLimitBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.tenorDays = tenorDays;
        this.score = score;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getScore() {
        return score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public SpendLimitBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SpendLimitBaselineStatus.IN_REVIEW || next == SpendLimitBaselineStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == SpendLimitBaselineStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == SpendLimitBaselineStatus.REOPENED || next == SpendLimitBaselineStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "spend limit baseline", code);
    }

    public double weightedValue() {
        return Math.round(((double) tenorDays + score) * 100.0) / 100.0;
    }

    public SpendLimitBaseline copy() {
        return new SpendLimitBaseline(code, name, active, tenorDays, score, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
